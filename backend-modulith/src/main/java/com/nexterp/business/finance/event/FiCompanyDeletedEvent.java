package com.nexterp.business.finance.event;

/**
 * 公司代码删除(软删)事件
 *
 * @author NextERP
 */
public record FiCompanyDeletedEvent(
        Long companyId,
        String companyCode,
        Long tenantId
) {
}
