package com.nexterp.business.supply.event;

import java.math.BigDecimal;

/**
 * 采购申请自动创建事件 (MRP 引擎产出)
 *
 * @author NextERP
 */
public record RequisitionAutoCreatedEvent(
        Long prId,
        String prNumber,
        Long materialId,
        BigDecimal quantity,
        String runNo,
        Long tenantId
) {
}
