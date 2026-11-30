package com.nexterp.business.finance.event;

/**
 * 控制范围更新事件
 *
 * @author NextERP
 */
public record FiControllingAreaUpdatedEvent(
        Long controllingAreaId,
        String controllingAreaCode,
        String controllingAreaName,
        Long tenantId
) {
}
