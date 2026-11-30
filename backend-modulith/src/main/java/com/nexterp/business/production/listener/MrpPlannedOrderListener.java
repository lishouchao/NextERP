package com.nexterp.business.production.listener;

import com.nexterp.business.production.application.service.BomExplosionService;
import com.nexterp.business.production.dto.BomNode;
import com.nexterp.business.supply.event.MrpPlannedOrderCreatedEvent;
import com.nexterp.engine.mrp.domain.model.MrpDemandRecord;
import com.nexterp.engine.mrp.domain.repository.MrpDemandRecordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * MRP 计划订单监听器 —— 自制计划订单展开 BOM 写相关需求(DEPENDENT)
 * 两遍式依赖需求闭环;完整不动点迭代列后续优化
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MrpPlannedOrderListener {

    private final BomExplosionService bomExplosionService;
    private final MrpDemandRecordRepository demandRecordRepository;

    @ApplicationModuleListener
    public void onPlannedOrderCreated(MrpPlannedOrderCreatedEvent event) {
        try {
            List<BomNode> nodes = bomExplosionService.explode(
                    event.materialId(), event.quantity(), event.finishDate(), event.tenantId(), null);
            for (BomNode node : nodes) {
                demandRecordRepository.save(MrpDemandRecord.builder()
                        .runHeaderId(event.runHeaderId())
                        .materialId(node.getMaterialId())
                        .materialCode(node.getMaterialCode())
                        .demandType("DEPENDENT")
                        .quantity(node.getCumulativeQty())
                        .requiredDate(event.finishDate() != null ? event.finishDate() : LocalDate.now())
                        .refType("PLANNED_ORDER")
                        .refId(event.plannedOrderId())
                        .status("OPEN")
                        .tenantId(event.tenantId())
                        .build());
            }
            log.info("[MRP] 计划订单相关需求落表: plannedOrderId={}, 组件 {} 项",
                    event.plannedOrderId(), nodes.size());
        } catch (Exception e) {
            log.warn("[MRP] 计划订单展开失败(不影响主流程): plannedOrderId={}, 原因: {}",
                    event.plannedOrderId(), e.getMessage());
        }
    }
}
