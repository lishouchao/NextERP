package com.orgmind.projector;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.orgmind.ingest.EventEnvelope;
import com.orgmind.state.StateMetric;
import com.orgmind.state.StateMetricRepository;

/**
 * MM 物料管理投影测试:采购链路状态机 + 收货/应付派生指标。
 */
@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:orgmind_mm;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.default_schema=public",
        "spring.sql.init.mode=never",
        "spring.rabbitmq.listener.simple.auto-startup=false"
})
class SupplyProjectorTest {

    @Autowired
    private SupplyProjector projector;

    @Autowired
    private StateMetricRepository metricRepository;

    @Autowired
    private TestStateSupport stateSupport;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void purchaseToReceiptFlow() throws Exception {
        apply("PurchaseReqCreatedEvent", "{\"prId\":1,\"prNumber\":\"PR-1\",\"tenantId\":1}");
        apply("PurchaseReqApprovedEvent", "{\"prId\":1,\"prNumber\":\"PR-1\",\"tenantId\":1,\"approvedBy\":\"a\"}");
        stateSupport.assertThatState("MM.PurchaseReq", "PR-1", "APPROVED");

        apply("PurchaseOrderCreatedEvent", "{\"poId\":1,\"poNumber\":\"PO-1\",\"tenantId\":1,\"vendorId\":5}");
        apply("PurchaseOrderApprovedEvent", "{\"poId\":1,\"poNumber\":\"PO-1\",\"tenantId\":1,\"approvedBy\":\"a\"}");
        stateSupport.assertThatState("MM.PurchaseOrder", "PO-1", "APPROVED");

        // 收货:订单 → GOODS_RECEIVED,金额进收货与应付派生
        apply("GoodsReceiptPostedEvent",
                "{\"materialDocId\":9,\"materialDocument\":\"MD-1\",\"movementType\":\"101\",\"tenantId\":1,\"purchaseOrder\":\"PO-1\",\"totalAmount\":800}");
        stateSupport.assertThatState("MM.PurchaseOrder", "PO-1", "GOODS_RECEIVED");
        assertThat(metric("mm.receipt.amount")).isEqualByComparingTo("800");
        assertThat(metric("ap.derived.amount")).isEqualByComparingTo("800");

        // 发票校验:三方匹配金额
        apply("InvoiceVerifiedEvent",
                "{\"invoiceId\":3,\"invoiceNumber\":\"IV-1\",\"tenantId\":1,\"vendorId\":5,\"grossAmount\":800}");
        stateSupport.assertThatState("MM.Invoice", "IV-1", "VERIFIED");
        assertThat(metric("ap.verified.amount")).isEqualByComparingTo("800");

        // 物料主数据
        apply("MaterialCreatedEvent",
                "{\"materialId\":1,\"materialNumber\":\"M-1002\",\"materialType\":\"FERT\",\"tenantId\":1,\"description\":\"测试\"}");
        stateSupport.assertThatState("MM.Material", "M-1002", "CREATED");
    }

    @Test
    void mrpRunProjectsPlannedOrdersAndRequisitions() throws Exception {
        // MRP 运行完成(汇总)
        apply("MrpRunCompletedEvent",
                "{\"runNo\":\"MRP-2026-001\",\"tenantId\":1,\"materialCount\":5,\"demandCount\":8,\"supplyCount\":3,\"plannedOrderCount\":2,\"prCount\":1}");
        stateSupport.assertThatState("MM.MrpRun", "MRP-2026-001", "COMPLETED");

        // 计划订单
        apply("MrpPlannedOrderCreatedEvent",
                "{\"plannedOrderId\":101,\"runHeaderId\":1,\"materialId\":1,\"materialCode\":\"M-1001\",\"plantId\":1,\"quantity\":500,\"finishDate\":\"2026-12-10\",\"tenantId\":1}");
        stateSupport.assertThatState("MM.PlannedOrder", "PL-101", "CREATED");
        assertThat(metric("mm.planned.count")).isEqualByComparingTo("1");

        // 自动采购申请
        apply("RequisitionAutoCreatedEvent",
                "{\"prId\":21,\"prNumber\":\"PR-AUTO-1\",\"materialId\":1,\"quantity\":200,\"runNo\":\"MRP-2026-001\",\"tenantId\":1}");
        stateSupport.assertThatState("MM.PurchaseReq", "PR-AUTO-1", "CREATED");
    }

    private void apply(String simpleName, String payload) throws Exception {
        String eventType = "com.nexterp.business.supply.event." + simpleName;
        projector.apply(new EventEnvelope(eventType, "key-" + simpleName, 1L, payload),
                objectMapper.readTree(payload));
    }

    private BigDecimal metric(String key) {
        return metricRepository.findByTenantIdAndMetricKeyAndDimsAndWindow(1L, key, "{}", "total")
                .map(StateMetric::getValue)
                .orElse(BigDecimal.ZERO);
    }
}
