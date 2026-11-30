package com.nexterp.business.finance.event;

import java.math.BigDecimal;
import java.util.List;

/**
 * 未清项清账事件
 * OrgMind 消费投影应收账龄、回款风险
 *
 * @author NextERP
 */
public record OpenItemClearedEvent(
        List<Long> clearedItemIds,
        Long partnerId,
        String openItemType,
        BigDecimal totalAmount,
        Long tenantId
) {
}
