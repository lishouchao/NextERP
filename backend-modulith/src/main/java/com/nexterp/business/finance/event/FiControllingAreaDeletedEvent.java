package com.nexterp.business.finance.event;

/**
 * 控制范围删除(软删)事件
 *
 * @author NextERP
 */
public record FiControllingAreaDeletedEvent(
        Long controllingAreaId,
        String controllingAreaCode,
        Long tenantId
) {
}
