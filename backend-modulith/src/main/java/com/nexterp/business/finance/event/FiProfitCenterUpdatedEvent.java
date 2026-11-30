package com.nexterp.business.finance.event;

import java.time.LocalDate;

/**
 * 利润中心更新事件
 *
 * @author NextERP
 */
public record FiProfitCenterUpdatedEvent(
        Long profitCenterId,
        String profitCenterCode,
        String profitCenterName,
        LocalDate validFrom,
        LocalDate validTo,
        Long tenantId
) {
}
