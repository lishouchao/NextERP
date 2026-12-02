package com.orgmind.projector;

import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.orgmind.ingest.EventEnvelope;
import com.orgmind.state.MetricService;
import com.orgmind.state.StateService;

/**
 * PP 生产计划投影器(W5)
 *
 * <p>实体与状态机:</p>
 * <ul>
 *   <li>PP.Bom / PP.Routing:CREATED(主数据)</li>
 *   <li>PP.ProductionOrder:CREATED → S{newStatus}(状态码原样,语义映射列 M1)/
 *       IN_PROGRESS / COMPLETED(由工序事件推断)</li>
 *   <li>PP.Operation:RUNNING → COMPLETED(键 = 生产订单号-工序序号)</li>
 * </ul>
 *
 * <p>指标:pp.wip.count(在制工序数,开工 +1 / 完工 −1)。</p>
 */
@Component
public class ProductionProjector implements Projector {

    private static final Logger log = LoggerFactory.getLogger(ProductionProjector.class);

    private static final String EVENT_PACKAGE = "com.nexterp.business.production.event.";

    private static final String ORDER_TYPE = "PP.ProductionOrder";
    private static final String OPERATION_TYPE = "PP.Operation";
    private static final String BOM_TYPE = "PP.Bom";
    private static final String ROUTING_TYPE = "PP.Routing";

    private static final String METRIC_WIP = "pp.wip.count";

    private final StateService stateService;
    private final MetricService metricService;

    /** 工序事件只带 productionOrderId,用创建事件建立 orderId → orderNo 映射(M0 内存态,重放可重建) */
    private final ConcurrentHashMap<Long, String> orderKeyByOrderId = new ConcurrentHashMap<>();

    public ProductionProjector(StateService stateService, MetricService metricService) {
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
            // ---------- 主数据 ----------
            case "BomCreatedEvent" -> upsertKey(event, BOM_TYPE, "bomCode", "CREATED", payload);
            case "RoutingCreatedEvent" -> upsertKey(event, ROUTING_TYPE, "routingCode", "CREATED", payload);

            // ---------- 生产订单 ----------
            case "ProductionOrderCreatedEvent" -> {
                String orderNo = text(payload, "orderNo");
                JsonNode orderId = payload.get("orderId");
                if (orderNo != null && orderId != null && !orderId.isNull()) {
                    orderKeyByOrderId.put(orderId.asLong(), orderNo);
                }
                upsertKey(event, ORDER_TYPE, "orderNo", "CREATED", payload);
            }
            case "ProductionOrderStatusChangedEvent" -> {
                String orderNo = text(payload, "orderNo");
                JsonNode newStatus = payload.get("newStatus");
                if (orderNo != null && newStatus != null && !newStatus.isNull()) {
                    // 状态码原样保留(M0);语义映射(下达/完工/结算)在 M1 结合口径补齐
                    upsert(event, ORDER_TYPE, orderNo, "S" + newStatus.asInt(), payload);
                }
            }

            // ---------- 工序 ----------
            case "OperationStartedEvent" -> {
                String opKey = operationKey(payload);
                if (opKey != null) {
                    String orderKey = orderKeyOf(payload);
                    upsert(event, OPERATION_TYPE, opKey, "RUNNING", payload);
                    if (orderKey != null) {
                        upsert(event, ORDER_TYPE, orderKey, "IN_PROGRESS", payload);
                    }
                    metricService.adjust(event.tenantId(), METRIC_WIP, java.math.BigDecimal.ONE);
                }
            }
            case "OperationCompletedEvent" -> {
                String opKey = operationKey(payload);
                if (opKey != null) {
                    upsert(event, OPERATION_TYPE, opKey, "COMPLETED", payload);
                    metricService.adjust(event.tenantId(), METRIC_WIP, java.math.BigDecimal.ONE.negate());
                }
            }

            default -> log.debug("生产计划事件暂未接线: {}", simpleName);
        }
    }

    /** 工序键:生产订单键-工序序号 */
    private String operationKey(JsonNode payload) {
        String orderKey = orderKeyOf(payload);
        JsonNode seq = payload.get("sequenceNo");
        if (orderKey == null || seq == null || seq.isNull()) {
            return null;
        }
        return orderKey + "-" + seq.asInt();
    }

    /** 订单键:优先 orderNo;缺失时经 orderId 映射回查,再退化 PPID-{id} */
    private String orderKeyOf(JsonNode payload) {
        String orderNo = text(payload, "orderNo");
        if (orderNo != null) {
            return orderNo;
        }
        JsonNode productionOrderId = payload.get("productionOrderId");
        if (productionOrderId != null && !productionOrderId.isNull()) {
            return orderKeyByOrderId.getOrDefault(productionOrderId.asLong(),
                    "PPID-" + productionOrderId.asLong());
        }
        return null;
    }

    private void upsertKey(EventEnvelope event, String type, String keyField, String status, JsonNode payload) {
        String key = text(payload, keyField);
        if (key == null) {
            log.warn("{} 缺少业务键 {},跳过状态投影: {}", type, keyField, payload);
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
}
