package com.nexterp.business.production.application.service;

import com.nexterp.business.production.domain.model.ProBom;
import com.nexterp.business.production.domain.model.ProBomDetail;
import com.nexterp.business.production.domain.repository.ProBomDetailRepository;
import com.nexterp.business.production.domain.repository.ProBomRepository;
import com.nexterp.business.production.dto.BomNode;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * BOM 展开器 —— 递归展开(虚拟件穿透/替代择优/废品放大复合/生效期过滤/环检测)
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BomExplosionService {

    private static final int MAX_DEPTH = 15;

    private final ProBomRepository bomRepository;
    private final ProBomDetailRepository bomDetailRepository;

    /**
     * 展开产品 BOM
     *
     * @param productId 产品物料
     * @param qty       产品数量
     * @param date      生效日(取该日有效的 BOM 与行)
     * @param tenantId  租户
     * @param bomId     指定 BOM(空=取产品默认首张有效 BOM)
     */
    @Transactional(readOnly = true)
    public List<BomNode> explode(Long productId, BigDecimal qty, LocalDate date,
                                 Long tenantId, Long bomId) {
        ProBom rootBom = resolveBom(productId, date, tenantId, bomId);
        List<BomNode> nodes = new ArrayList<>();
        Set<Long> path = new HashSet<>();
        explodeRecursive(rootBom, qty, date, tenantId, 0L, nodes, path);
        return nodes;
    }

    private ProBom resolveBom(Long productId, LocalDate date, Long tenantId, Long bomId) {
        if (bomId != null) {
            ProBom bom = bomRepository.findById(bomId)
                    .orElseThrow(() -> new BusinessException("BOM 不存在: id=" + bomId));
            if (!bom.isValid()) {
                throw new BusinessException("BOM 不在有效期内: " + bom.getBomCode());
            }
            return bom;
        }
        return bomRepository.findByProductIdAndTenantIdAndIsDeletedFalse(productId, tenantId).stream()
                .filter(ProBom::isValid)
                .filter(b -> b.getProductId().equals(productId))
                .filter(ProBom::isEnabled)
                .findFirst()
                .orElseThrow(() -> new BusinessException("产品无有效 BOM: productId=" + productId));
    }

    private void explodeRecursive(ProBom bom, BigDecimal parentQty, LocalDate date, Long tenantId,
                                  Long level, List<BomNode> nodes, Set<Long> path) {
        if (level >= MAX_DEPTH) {
            throw new BusinessException("BOM 展开超过最大深度 " + MAX_DEPTH + "(疑似环): bomId=" + bom.getId());
        }
        if (!path.add(bom.getId())) {
            throw new BusinessException("BOM 环检测触发: bomId=" + bom.getId());
        }

        List<ProBomDetail> details = bomDetailRepository.findByBomIdOrderByLineNo(bom.getId());
        // 替代组择优:同一 substituteGroup 内取生效行中最小 lineNo
        Set<String> consumedSubstituteGroups = new HashSet<>();

        for (ProBomDetail detail : details) {
            // 行级生效期过滤
            if (detail.getEffectiveStartDate() != null && date.isBefore(detail.getEffectiveStartDate())) {
                continue;
            }
            if (detail.getEffectiveEndDate() != null && date.isAfter(detail.getEffectiveEndDate())) {
                continue;
            }

            // 替代组择优:组内首行生效即用之,后续行跳过
            if (detail.getSubstituteGroup() != null && !detail.getSubstituteGroup().isBlank()) {
                if (consumedSubstituteGroups.contains(detail.getSubstituteGroup())) {
                    continue;
                }
                consumedSubstituteGroups.add(detail.getSubstituteGroup());
            }

            // 废品放大(实体方法已内置 quantity×(1+scrapRate/100))
            BigDecimal actualQty = detail.getActualQuantity() == null
                    ? BigDecimal.ZERO : detail.getActualQuantity();
            BigDecimal cumulativeQty = actualQty.multiply(parentQty);

            if (detail.getComponentType() != null && detail.getComponentType() == 2) {
                // 虚拟件:穿透展开其子 BOM,自身不出节点
                bomRepository.findByProductIdAndTenantIdAndIsDeletedFalse(detail.getComponentId(), tenantId)
                        .stream().filter(ProBom::isValid).findFirst()
                        .ifPresent(subBom -> explodeRecursive(subBom, cumulativeQty, date, tenantId,
                                level + 1, nodes, path));
                continue;
            }

            nodes.add(BomNode.builder()
                    .materialId(detail.getComponentId())
                    .materialCode(detail.getComponentCode())
                    .level(level + 1)
                    .cumulativeQty(cumulativeQty)
                    .bomId(bom.getId())
                    .bomDetailId(detail.getId())
                    .scrapRate(detail.getScrapRate())
                    .keyComponent(detail.getIsKeyComponent())
                    .build());
        }

        path.remove(bom.getId());
    }
}
