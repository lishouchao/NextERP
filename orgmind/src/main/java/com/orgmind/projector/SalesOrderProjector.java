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
 * SD 销售订单投影器(W1–2 覆盖核心生命周期,对应 docs/14 §4.1 映射表)
 *
 * <p>状态机:CREATED → APPROVED / REJECTED → ISSUED → POSTED;
 * 指标:sd.backlog.amount(未交付在手订单额)、sd.billed.amount(已开票额)。</p>
 */
@Component
public class SalesOrderProjector implements Projector {

    private static final Logger log = LoggerFactory.getLogger(SalesOrderProjector.class);

    private static final String EVENT_PACKAGE = "com.nexterp.business.sales.event.";
    private static final String ENTITY_TYPE = "SD.SalesOrder";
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
        String orderNumber = text(payload, "orderNumber");
        BigDecimal netValue = decimal(payload, "netValue");

        if (orderNumber == null) {
            log.warn("销售事件缺少 orderNumber,跳过状态投影: {}", event.eventType());
            return;
        }

        switch (simpleName) {
            case "SalesOrderCreatedEvent" -> {
                upsert(event, orderNumber, "CREATED", payload);
                metricService.adjust(event.tenantId(), METRIC_BACKLOG, netValue);
            }
            case "SalesOrderApprovedEvent" -> upsert(event, orderNumber, "APPROVED", payload);
            case "SalesOrderRejectedEvent" -> {
                upsert(event, orderNumber, "REJECTED", payload);
                metricService.adjust(event.tenantId(), METRIC_BACKLOG, negate(netValue));
            }
            case "GoodsIssuePostedEvent" -> {
                // 发货出库:backlog 减少(M0 整单近似,行级精确化列 M1 前置改造)
                // 事件由生产端补充了 orderNumber / orderNetValue 上下文
                String giOrderNumber = text(payload, "orderNumber");
                BigDecimal giNetValue = decimal(payload, "orderNetValue");
                if (giOrderNumber != null) {
                    upsert(event, giOrderNumber, "ISSUED", payload);
                    metricService.adjust(event.tenantId(), METRIC_BACKLOG, negate(giNetValue));
                } else {
                    log.warn("发货过账事件缺少订单上下文,跳过投影: {}", payload);
                }
            }
            case "BillingPostedEvent" -> {
                // 事件由生产端补充了 orderNumber 上下文
                String billOrderNumber = text(payload, "orderNumber");
                if (billOrderNumber != null) {
                    upsert(event, billOrderNumber, "POSTED", payload);
                }
                metricService.adjust(event.tenantId(), METRIC_BILLED, netValue);
            }
            default -> log.debug("销售事件暂未接线: {}", simpleName);
        }
    }

    private void upsert(EventEnvelope event, String orderNumber, String status, JsonNode payload) {
        stateService.upsert(event.tenantId(), ENTITY_TYPE, orderNumber, status, payload.toString());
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
