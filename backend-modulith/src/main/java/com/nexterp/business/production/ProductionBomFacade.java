package com.nexterp.business.production;

import com.nexterp.business.production.application.service.BomExplosionService;
import com.nexterp.business.production.domain.model.ProRouting;
import com.nexterp.business.production.domain.model.ProRoutingDetail;
import com.nexterp.business.production.domain.repository.ProRoutingRepository;
import com.nexterp.business.production.dto.BomNode;
import com.nexterp.engine.costing.dto.RoutingActivityInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 生产 Facade —— engine/costing 访问 BOM/工艺的唯一入口
 * (根包类默认即模块 API;引擎不得 import production 内部包)
 *
 * @author NextERP
 */
@Component
@RequiredArgsConstructor
public class ProductionBomFacade {

    private final BomExplosionService bomExplosionService;
    private final ProRoutingRepository routingRepository;

    /**
     * BOM 展开(委托生产模块展开器)
     */
    public List<BomNode> explodeBom(Long productId, BigDecimal qty, LocalDate date,
                                    Long tenantId, Long bomId) {
        return bomExplosionService.explode(productId, qty, date, tenantId, bomId);
    }

    /**
     * 取产品默认工艺的工序工时费率(costing 滚算工时层输入)
     */
    public List<RoutingActivityInfo> getRoutingActivities(Long productId, Long tenantId) {
        return routingRepository.findByProductIdAndTenantId(productId, tenantId).stream()
                .filter(r -> Boolean.TRUE.equals(r.getIsDefault()))
                .findFirst()
                .or(() -> routingRepository.findByProductIdAndTenantId(productId, tenantId).stream().findFirst())
                .map(this::toActivities)
                .orElse(List.of());
    }

    private List<RoutingActivityInfo> toActivities(ProRouting routing) {
        return routing.getDetails().stream()
                .map(this::toActivity)
                .toList();
    }

    private RoutingActivityInfo toActivity(ProRoutingDetail detail) {
        return RoutingActivityInfo.builder()
                .sequenceNo(detail.getSequenceNo())
                .workCenterId(detail.getWorkCenterId())
                .standardManHours(detail.getStandardManHours())
                .standardMachineHours(detail.getStandardMachineHours())
                .laborRate(detail.getLaborRate())
                .machineRate(detail.getMachineRate())
                .variableOverheadRate(detail.getVariableOverheadRate())
                .fixedOverheadRate(detail.getFixedOverheadRate())
                .build();
    }
}
