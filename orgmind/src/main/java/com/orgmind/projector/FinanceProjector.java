package com.orgmind.projector;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.orgmind.ingest.EventEnvelope;
import com.orgmind.state.StateService;

/**
 * FI 财务投影器:主数据(公司/控制范围/利润中心)+ 凭证过账 + 未清项清账。
 *
 * <p>实体与状态:</p>
 * <ul>
 *   <li>FI.Company、FI.ControllingArea、FI.ProfitCenter:CREATED → UPDATED → DELETED</li>
 *   <li>FI.JournalEntry:POSTED(键 = JE-{entryId})</li>
 *   <li>FI.OpenItem:CLEARED(键 = {partnerId}-{openItemType})</li>
 * </ul>
 *
 * <p>指标:fi.posted.amount(记账金额)、fi.cleared.amount(清账金额)。</p>
 */
@Component
public class FinanceProjector implements Projector {

    private static final Logger log = LoggerFactory.getLogger(FinanceProjector.class);

    private static final String EVENT_PACKAGE = "com.nexterp.business.finance.event.";

    private static final String COMPANY_TYPE = "FI.Company";
    private static final String CONTROLLING_AREA_TYPE = "FI.ControllingArea";
    private static final String PROFIT_CENTER_TYPE = "FI.ProfitCenter";

    private final StateService stateService;
    private final com.orgmind.state.MetricService metricService;

    public FinanceProjector(StateService stateService, com.orgmind.state.MetricService metricService) {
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
            case "FiCompanyCreatedEvent" -> upsert(event, COMPANY_TYPE,
                    text(payload, "companyCode"), "CREATED", payload);
            case "FiCompanyUpdatedEvent" -> upsert(event, COMPANY_TYPE,
                    text(payload, "companyCode"), "UPDATED", payload);
            case "FiCompanyDeletedEvent" -> upsert(event, COMPANY_TYPE,
                    text(payload, "companyCode"), "DELETED", payload);

            case "FiControllingAreaCreatedEvent" -> upsert(event, CONTROLLING_AREA_TYPE,
                    text(payload, "controllingAreaCode"), "CREATED", payload);
            case "FiControllingAreaUpdatedEvent" -> upsert(event, CONTROLLING_AREA_TYPE,
                    text(payload, "controllingAreaCode"), "UPDATED", payload);
            case "FiControllingAreaDeletedEvent" -> upsert(event, CONTROLLING_AREA_TYPE,
                    text(payload, "controllingAreaCode"), "DELETED", payload);

            case "FiProfitCenterCreatedEvent" -> upsert(event, PROFIT_CENTER_TYPE,
                    text(payload, "profitCenterCode"), "CREATED", payload);
            case "FiProfitCenterUpdatedEvent" -> upsert(event, PROFIT_CENTER_TYPE,
                    text(payload, "profitCenterCode"), "UPDATED", payload);
            case "FiProfitCenterDeletedEvent" -> upsert(event, PROFIT_CENTER_TYPE,
                    text(payload, "profitCenterCode"), "DELETED", payload);

            // ---------- 凭证过账(E3:FI 自动记账结果) ----------
            case "JournalEntryPostedEvent" -> {
                JsonNode entryId = payload.get("entryId");
                if (entryId != null && !entryId.isNull()) {
                    upsert(event, "FI.JournalEntry", "JE-" + entryId.asLong(), "POSTED", payload);
                }
                metricService.adjust(event.tenantId(), "fi.posted.amount",
                        payload.get("totalAmount") != null && !payload.get("totalAmount").isNull()
                                ? payload.get("totalAmount").decimalValue() : null);
            }

            // ---------- 未清项清账(AR/AP) ----------
            case "OpenItemClearedEvent" -> {
                String partnerId = text(payload, "partnerId");
                String openItemType = text(payload, "openItemType");
                if (partnerId != null) {
                    upsert(event, "FI.OpenItem", partnerId + "-" + (openItemType == null ? "?" : openItemType),
                            "CLEARED", payload);
                }
                metricService.adjust(event.tenantId(), "fi.cleared.amount",
                        payload.get("totalAmount") != null && !payload.get("totalAmount").isNull()
                                ? payload.get("totalAmount").decimalValue() : null);
            }

            default -> log.debug("财务事件暂未接线: {}", simpleName);
        }
    }

    private void upsert(EventEnvelope event, String entityType, String entityKey, String status, JsonNode payload) {
        if (entityKey == null) {
            log.warn("{} 缺少业务键,跳过状态投影: {}", entityType, payload);
            return;
        }
        stateService.upsert(event.tenantId(), entityType, entityKey, status, payload.toString());
    }

    private static String text(JsonNode node, String field) {
        JsonNode value = node.get(field);
        return value == null || value.isNull() ? null : value.asText();
    }
}
