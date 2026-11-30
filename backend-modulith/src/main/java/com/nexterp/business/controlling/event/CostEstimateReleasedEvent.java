package com.nexterp.business.controlling.event;

import java.math.BigDecimal;

/**
 * 成本估算发布事件
 * OrgMind 消费投影单位成本趋势、料工费占比
 *
 * @author NextERP
 */
public record CostEstimateReleasedEvent(
        String estimateNumber,
        Long materialId,
        String materialCode,
        String plantCode,
        BigDecimal quantity,
        BigDecimal unitCost,
        BigDecimal materialCost,
        BigDecimal laborCost,
        BigDecimal overheadCost,
        String costVersion,
        Long tenantId
) {
}
