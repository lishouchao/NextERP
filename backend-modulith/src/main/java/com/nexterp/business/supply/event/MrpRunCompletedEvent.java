package com.nexterp.business.supply.event;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * MRP 运行完成事件
 * OrgMind 消费投影缺料风险指数、库存健康度
 *
 * @author NextERP
 */
public record MrpRunCompletedEvent(
        String runNo,
        Long tenantId,
        Integer materialCount,
        Integer demandCount,
        Integer supplyCount,
        Integer plannedOrderCount,
        Integer prCount,
        List<ShortageLine> shortages
) {

    /**
     * 缺料行 (OrgMind 缺料风险核心输入)
     */
    public record ShortageLine(
            Long materialId,
            String materialCode,
            Long plantId,
            BigDecimal shortageQty,
            LocalDate requiredDate
    ) {
    }
}
