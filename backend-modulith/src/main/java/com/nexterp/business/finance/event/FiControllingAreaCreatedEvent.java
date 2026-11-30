package com.nexterp.business.finance.event;

/**
 * 控制范围创建事件
 *
 * @author NextERP
 */
public record FiControllingAreaCreatedEvent(
        Long controllingAreaId,
        String controllingAreaCode,
        String controllingAreaName,
        Long tenantId
) {
}
