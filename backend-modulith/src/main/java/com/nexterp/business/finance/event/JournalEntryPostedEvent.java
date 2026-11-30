package com.nexterp.business.finance.event;

import java.math.BigDecimal;

/**
 * 凭证过账事件(自动记账完成后发布,补维度供 OrgMind)
 *
 * @author NextERP
 */
public record JournalEntryPostedEvent(
        Long tenantId,
        Integer fiscalYear,
        Long entryId,
        String companyCode,
        BigDecimal totalAmount,
        Long partnerId
) {
}
