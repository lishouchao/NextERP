package com.nexterp.business.finance.event;

/**
 * 利润中心删除(软删)事件
 *
 * @author NextERP
 */
public record FiProfitCenterDeletedEvent(
        Long profitCenterId,
        String profitCenterCode,
        Long tenantId
) {
}
