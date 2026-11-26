package com.nexterp.business.sales.event;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 发货过账事件
 *
 * @author NextERP
 */
public record GoodsIssuePostedEvent(
        /**
         * 交货单ID
         */
        Long deliveryId,

        /**
         * 交货单号
         */
        String deliveryNumber,

        /**
         * 租户ID
         */
        Long tenantId,

        /**
         * 实际发货日期
         */
        LocalDate actualGiDate,

        /**
         * 关联销售订单ID(下游状态投影用)
         */
        Long orderId,

        /**
         * 关联销售订单号
         */
        String orderNumber,

        /**
         * 本次发货对应的订单净值(M0 整单近似)
         */
        BigDecimal orderNetValue
) {
}
