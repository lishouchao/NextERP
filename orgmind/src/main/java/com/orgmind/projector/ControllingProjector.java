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
 * CO 成本控制投影器:标准成本释放 / 订单成本确定 / 结算。
 *
 * <p>实体与状态:</p>
 * <ul>
 *   <li>CO.CostEstimate:RELEASED(键 = 估算单号)</li>
 *   <li>CO.ProductionCost:DETERMINED(键 = 生产订单号)</li>
 *   <li>CO.Settlement:EXECUTED(键 = 生产订单号)</li>
 * </ul>
 *
 * <p>指标:co.settled.amount(结算金额累计)。</p>
 */
@Component
public class ControllingProjector implements Projector {

    private static final Logger log = LoggerFactory.getLogger(ControllingProjector.class);

    private static final String EVENT_PACKAGE = "com.nexterp.business.controlling.event.";

    private static final String ESTIMATE_TYPE = "CO.CostEstimate";
    private static final String PRODUCTION_COST_TYPE = "CO.ProductionCost";
    private static final String SETTLEMENT_TYPE = "CO.Settlement";

    private static final String METRIC_SETTLED = "co.settled.amount";

    private final StateService stateService;
    private final MetricService metricService;

    public ControllingProjector(StateService stateService, MetricService metricService) {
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

        switch (simpleName) {
            case "CostEstimateReleasedEvent" -> upsertKey(event, ESTIMATE_TYPE,
                    text(payload, "estimateNumber"), "RELEASED", payload);
            case "ProductionOrderCostDeterminedEvent" -> upsertKey(event, PRODUCTION_COST_TYPE,
                    text(payload, "orderNo"), "DETERMINED", payload);
            case "SettlementExecutedEvent" -> {
                String orderNumber = text(payload, "orderNumber");
                if (orderNumber != null) {
                    upsert(event, SETTLEMENT_TYPE, orderNumber, "EXECUTED", payload);
                }
                metricService.adjust(event.tenantId(), METRIC_SETTLED, decimal(payload, "totalSettled"));
            }
            default -> log.debug("成本控制事件暂未接线: {}", simpleName);
        }
    }

    private void upsertKey(EventEnvelope event, String type, String key, String status, JsonNode payload) {
        if (key == null) {
            log.warn("{} 缺少业务键,跳过状态投影: {}", type, payload);
            return;
        }
        upsert(event, type, key, status, payload);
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
}
