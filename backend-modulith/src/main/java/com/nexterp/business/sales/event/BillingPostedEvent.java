package com.nexterp.business.sales.event;

import java.math.BigDecimal;

/**
 * 开票过账事件
 *
 * @author NextERP
 */
public record BillingPostedEvent(
        /**
         * 开票单ID
         */
        Long billingId,

        /**
         * 开票单号
         */
        String billingNumber,

        /**
         * 租户ID
         */
        Long tenantId,

        /**
         * 净值
         */
        BigDecimal netValue,

        /**
         * 税额
         */
        BigDecimal taxAmount,

        /**
         * 关联销售订单ID(下游状态投影用)
         */
        Long orderId,

        /**
         * 关联销售订单号
         */
        String orderNumber,

        /**
         * 售达方客户ID (E3:FI 自动记账 AR 未清项伙伴维度)
         */
        Long customerId
) {
}
