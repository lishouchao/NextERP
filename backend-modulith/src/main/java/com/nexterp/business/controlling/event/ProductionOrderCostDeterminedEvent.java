package com.nexterp.business.controlling.event;

import java.math.BigDecimal;

/**
 * 生产订单成本确定事件 (订单计划成本即时滚算)
 * production 监听回写订单 plannedCost/plannedUnitCost
 *
 * @author NextERP
 */
public record ProductionOrderCostDeterminedEvent(
        Long orderId,
        String orderNo,
        String estimateNumber,
        BigDecimal plannedCost,
        BigDecimal plannedUnitCost,
        Long tenantId
) {
}
