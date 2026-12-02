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
 * MM 物料管理投影器(W5):采购链路 + MRP 运行结果。
 *
 * <p>实体与状态机:</p>
 * <ul>
 *   <li>MM.PurchaseReq:CREATED → APPROVED(含 MRP 自动生成)</li>
 *   <li>MM.PurchaseOrder:CREATED → APPROVED → GOODS_RECEIVED</li>
 *   <li>MM.Invoice:VERIFIED</li>
 *   <li>MM.Material:CREATED</li>
 *   <li>MM.PlannedOrder:CREATED(MRP 计划订单,键 = PL-{plannedOrderId})</li>
 *   <li>MM.MrpRun:COMPLETED(键 = runNo,payload 含汇总与短缺行)</li>
 * </ul>
 *
 * <p>指标:mm.receipt.amount(收货金额)、ap.derived.amount(应付派生,
 * 收货+发票校验双口径,M1 与 FI 对账)、ap.verified.amount(发票校验金额)、
 * mm.planned.count(计划订单累计)。</p>
 */
@Component
public class SupplyProjector implements Projector {

    private static final Logger log = LoggerFactory.getLogger(SupplyProjector.class);

    private static final String EVENT_PACKAGE = "com.nexterp.business.supply.event.";

    private static final String PR_TYPE = "MM.PurchaseReq";
    private static final String PO_TYPE = "MM.PurchaseOrder";
    private static final String INVOICE_TYPE = "MM.Invoice";
    private static final String MATERIAL_TYPE = "MM.Material";

    private static final String METRIC_RECEIPT = "mm.receipt.amount";
    private static final String METRIC_AP_DERIVED = "ap.derived.amount";
    private static final String METRIC_AP_VERIFIED = "ap.verified.amount";

    private final StateService stateService;
    private final MetricService metricService;

    public SupplyProjector(StateService stateService, MetricService metricService) {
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
            // ---------- 采购申请 ----------
            case "PurchaseReqCreatedEvent" -> upsertIfPresent(event, PR_TYPE,
                    text(payload, "prNumber"), "CREATED", payload);
            case "PurchaseReqApprovedEvent" -> upsertIfPresent(event, PR_TYPE,
                    text(payload, "prNumber"), "APPROVED", payload);

            // ---------- 采购订单 ----------
            case "PurchaseOrderCreatedEvent" -> upsertIfPresent(event, PO_TYPE,
                    text(payload, "poNumber"), "CREATED", payload);
            case "PurchaseOrderApprovedEvent" -> upsertIfPresent(event, PO_TYPE,
                    text(payload, "poNumber"), "APPROVED", payload);
            case "GoodsReceiptPostedEvent" -> {
                // 收货:订单推进到 GOODS_RECEIVED;金额进收货与应付派生
                String poNumber = text(payload, "purchaseOrder");
                BigDecimal totalAmount = decimal(payload, "totalAmount");
                if (poNumber != null) {
                    upsert(event, PO_TYPE, poNumber, "GOODS_RECEIVED", payload);
                }
                metricService.adjust(event.tenantId(), METRIC_RECEIPT, totalAmount);
                metricService.adjust(event.tenantId(), METRIC_AP_DERIVED, totalAmount);
            }

            // ---------- 发票校验(三方匹配) ----------
            case "InvoiceVerifiedEvent" -> {
                upsertIfPresent(event, INVOICE_TYPE,
                        text(payload, "invoiceNumber"), "VERIFIED", payload);
                metricService.adjust(event.tenantId(), METRIC_AP_VERIFIED,
                        decimal(payload, "grossAmount"));
            }

            // ---------- 物料主数据 ----------
            case "MaterialCreatedEvent" -> upsertIfPresent(event, MATERIAL_TYPE,
                    text(payload, "materialNumber"), "CREATED", payload);

            // ---------- MRP(计划运行结果) ----------
            case "MrpPlannedOrderCreatedEvent" -> {
                JsonNode plannedOrderId = payload.get("plannedOrderId");
                if (plannedOrderId != null && !plannedOrderId.isNull()) {
                    upsert(event, "MM.PlannedOrder", "PL-" + plannedOrderId.asLong(), "CREATED", payload);
                    metricService.adjust(event.tenantId(), "mm.planned.count", BigDecimal.ONE);
                }
            }
            case "MrpRunCompletedEvent" -> upsertIfPresent(event, "MM.MrpRun",
                    text(payload, "runNo"), "COMPLETED", payload);
            case "RequisitionAutoCreatedEvent" -> upsertIfPresent(event, PR_TYPE,
                    text(payload, "prNumber"), "CREATED", payload);

            default -> log.debug("物料管理事件暂未接线: {}", simpleName);
        }
    }

    private void upsertIfPresent(EventEnvelope event, String entityType, String key, String status, JsonNode payload) {
        if (key == null) {
            log.warn("{} 缺少业务键,跳过状态投影: {}", entityType, payload);
            return;
        }
        upsert(event, entityType, key, status, payload);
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
