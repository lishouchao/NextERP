package com.nexterp.business.supply.event;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * MRP 计划订单创建事件 (自制料计划供给)
 * production 监听:展开 BOM 写相关需求(DEPENDENT)
 *
 * @author NextERP
 */
public record MrpPlannedOrderCreatedEvent(
        Long plannedOrderId,
        Long runHeaderId,
        Long materialId,
        String materialCode,
        Long plantId,
        BigDecimal quantity,
        LocalDate finishDate,
        Long tenantId
) {
}
