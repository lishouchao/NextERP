package com.nexterp.business.controlling.event;

import java.math.BigDecimal;
import java.util.List;

/**
 * 内部订单结算执行事件
 * OrgMind 消费投影成本对象盈亏、期间费用结构
 *
 * @author NextERP
 */
public record SettlementExecutedEvent(
        Long orderId,
        String orderNumber,
        BigDecimal totalSettled,
        List<ReceiverLine> receivers,
        Long tenantId
) {

    /**
     * 接收方明细
     */
    public record ReceiverLine(
            String receiverType,
            String receiverCode,
            BigDecimal amount
    ) {
    }
}
