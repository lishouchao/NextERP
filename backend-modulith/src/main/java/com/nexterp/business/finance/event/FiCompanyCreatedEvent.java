package com.nexterp.business.finance.event;

/**
 * 公司代码创建事件
 *
 * @author NextERP
 */
public record FiCompanyCreatedEvent(
        Long companyId,
        String companyCode,
        String companyName,
        String currencyCode,
        Long tenantId
) {
}
