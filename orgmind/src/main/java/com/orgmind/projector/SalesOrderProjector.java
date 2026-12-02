package com.orgmind.projector;

import java.math.BigDecimal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.orgmind.ingest.EventEnvelope;
import com.orgmind.state.MetricService;
import com.orgmind.state.StateService;

/**
 * SD 销售模块投影器(docs/14 §4.1 映射表,W3 全事件覆盖)
 *
 * <p>实体与状态机:</p>
 * <ul>
 *   <li>SD.SalesOrder:CREATED → APPROVED / REJECTED → ISSUED → POSTED</li>
 *   <li>SD.Delivery:CREATED → GI_POSTED</li>
 *   <li>SD.Billing:CREATED → POSTED</li>
 *   <li>SD.CreditCheck:按客户维度记录 OK / WA / BL(冻结)</li>
 * </ul>
 *
 * <p>指标:sd.backlog.amount(在手订单额)、sd.billed.amount(已开票额)。</p>
 */
@Component
public class SalesOrderProjector implements Projector {

    private static final Logger log = LoggerFactory.getLogger(SalesOrderProjector.class);

    private static final String EVENT_PACKAGE = "com.nexterp.business.sales.event.";

    private static final String ORDER_TYPE = "SD.SalesOrder";
    private static final String DELIVERY_TYPE = "SD.Delivery";
    private static final String BILLING_TYPE = "SD.Billing";
    private static final String CREDIT_TYPE = "SD.CreditCheck";
    private static final String PRICING_TYPE = "SD.Pricing";

    private static final String METRIC_BACKLOG = "sd.backlog.amount";
    private static final String METRIC_BILLED = "sd.billed.amount";

    private final StateService stateService;
    private final MetricService metricService;

    public SalesOrderProjector(StateService stateService, MetricService metricService) {
        this.stateService = stateService;
        this.metricService = metricService;
    }

    @Override
    public boolean supports(String eventType) {
        return eventType != null && eventType.startsWith(EVENT_PACKAGE);
    }

    @Override
    public void apply(EventEnvelope event, JsonNode payload) {
        String simpleName = event.eventType().substring(EVENT_PACKAGE.length());
        BigDecimal netValue = decimal(payload, "netValue");

        switch (simpleName) {
            // ---------- 订单生命周期 ----------
            case "SalesOrderCreatedEvent" -> {
                String orderNumber = text(payload, "orderNumber");
                if (orderNumber == null) {
                    return;
                }
                upsert(event, ORDER_TYPE, orderNumber, "CREATED", payload);
                metricService.adjust(event.tenantId(), METRIC_BACKLOG, netValue);
            }
            case "SalesOrderApprovedEvent" -> {
                String orderNumber = text(payload, "orderNumber");
                if (orderNumber != null) {
                    upsert(event, ORDER_TYPE, orderNumber, "APPROVED", payload);
                }
            }
            case "SalesOrderRejectedEvent" -> {
                String orderNumber = text(payload, "orderNumber");
                if (orderNumber != null) {
                    upsert(event, ORDER_TYPE, orderNumber, "REJECTED", payload);
                    metricService.adjust(event.tenantId(), METRIC_BACKLOG, negate(netValue));
                }
            }

            // ---------- 信用检查(客户维度) ----------
            case "CreditCheckPerformedEvent" -> {
                JsonNode customerId = payload.get("customerId");
                String checkResult = text(payload, "checkResult");
                if (customerId != null && checkResult != null) {
                    upsert(event, CREDIT_TYPE, "CUST-" + customerId.asLong(),
                            "BL".equals(checkResult) ? "BLOCKED" : checkResult, payload);
                }
            }

            // ---------- 定价(engine/pricing 发布于 sales 事件包) ----------
            case "PricingDeterminedEvent" -> {
                String docNumber = text(payload, "docNumber");
                if (docNumber != null) {
                    upsert(event, PRICING_TYPE, docNumber, "DETERMINED", payload);
                }
            }

            // ---------- 交货 ----------
            case "DeliveryCreatedEvent" -> {
                String deliveryNumber = text(payload, "deliveryNumber");
                if (deliveryNumber != null) {
                    upsert(event, DELIVERY_TYPE, deliveryNumber, "CREATED", payload);
                }
            }
            case "GoodsIssuePostedEvent" -> {
                String deliveryNumber = text(payload, "deliveryNumber");
                if (deliveryNumber != null) {
                    upsert(event, DELIVERY_TYPE, deliveryNumber, "GI_POSTED", payload);
                }
                // 订单侧:事件由生产端补充 orderNumber / orderNetValue 上下文
                // backlog 减少(M0 整单近似,行级精确化列 M1 前置改造)
                String giOrderNumber = text(payload, "orderNumber");
                BigDecimal giNetValue = decimal(payload, "orderNetValue");
                if (giOrderNumber != null) {
                    upsert(event, ORDER_TYPE, giOrderNumber, "ISSUED", payload);
                    metricService.adjust(event.tenantId(), METRIC_BACKLOG, negate(giNetValue));
                }
            }

            // ---------- 开票 ----------
            case "BillingCreatedEvent" -> {
                String billingNumber = text(payload, "billingNumber");
                if (billingNumber != null) {
                    upsert(event, BILLING_TYPE, billingNumber, "CREATED", payload);
                }
            }
            case "BillingPostedEvent" -> {
                String billingNumber = text(payload, "billingNumber");
                if (billingNumber != null) {
                    upsert(event, BILLING_TYPE, billingNumber, "POSTED", payload);
                }
                // 订单侧:事件由生产端补充 orderNumber 上下文
                String billOrderNumber = text(payload, "orderNumber");
                if (billOrderNumber != null) {
                    upsert(event, ORDER_TYPE, billOrderNumber, "POSTED", payload);
                }
                metricService.adjust(event.tenantId(), METRIC_BILLED, netValue);
            }

            default -> log.debug("销售事件暂未接线: {}", simpleName);
        }
    }

    private void upsert(EventEnvelope event, String entityType, String entityKey, String status, JsonNode payload) {
        stateService.upsert(event.tenantId(), entityType, entityKey, status, payload.toString());
    }

    private static String text(JsonNode node, String field) {
        JsonNode value = node.get(field);
        return value == null || value.isNull() ? null : value.asText();
    }

    private static BigDecimal decimal(JsonNode node, String field) {
        JsonNode value = node.get(field);
        return value == null || value.isNull() ? null : value.decimalValue();
    }

    private static BigDecimal negate(BigDecimal value) {
        return value == null ? null : value.negate();
    }
}
