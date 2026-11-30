package com.nexterp.business.finance.event;

import java.time.LocalDate;

/**
 * 利润中心创建事件
 *
 * @author NextERP
 */
public record FiProfitCenterCreatedEvent(
        Long profitCenterId,
        String profitCenterCode,
        String profitCenterName,
        Long controllingAreaId,
        LocalDate validFrom,
        LocalDate validTo,
        Long tenantId
) {
}
