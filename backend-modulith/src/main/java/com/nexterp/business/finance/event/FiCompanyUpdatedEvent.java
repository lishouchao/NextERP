package com.nexterp.business.finance.event;

/**
 * 公司代码更新事件
 *
 * @author NextERP
 */
public record FiCompanyUpdatedEvent(
        Long companyId,
        String companyCode,
        String companyName,
        Long tenantId
) {
}
