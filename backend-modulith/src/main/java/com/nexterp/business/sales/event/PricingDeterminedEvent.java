package com.nexterp.business.sales.event;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 定价确定事件
 * E1:订单/开票定价完成后发布,OrgMind 消费投影毛利率
 *
 * @author NextERP
 */
public record PricingDeterminedEvent(
        String docType,
        Long docId,
        String docNumber,
        String procedureCode,
        LocalDate pricingDate,
        String currency,
        BigDecimal netValue,
        BigDecimal taxAmount,
        BigDecimal grossValue,
        Long tenantId,
        List<PricingConditionLine> lines
) {

    /**
     * 定价条件行 (与快照行同构)
     */
    public record PricingConditionLine(
            Integer stepNo,
            String conditionTypeCode,
            BigDecimal conditionValue,
            BigDecimal calcBase,
            boolean statistical,
            Long sourceConditionRecordId
    ) {
    }
}
