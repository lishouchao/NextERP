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
 * CO 成本控制投影测试:标准成本释放、订单成本确定、结算。
 */
@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:orgmind_co;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.default_schema=public",
        "spring.sql.init.mode=never",
        "spring.rabbitmq.listener.simple.auto-startup=false"
})
class ControllingProjectorTest {

    @Autowired
    private ControllingProjector projector;

    @Autowired
    private StateMetricRepository metricRepository;

    @Autowired
    private TestStateSupport stateSupport;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void costingFlowProjectsStatesAndSettlement() throws Exception {
        apply("CostEstimateReleasedEvent",
                "{\"estimateNumber\":\"CE-2026-001\",\"materialId\":1,\"materialCode\":\"M-1001\",\"plantCode\":\"1000\",\"quantity\":1000,\"unitCost\":12.5,\"materialCost\":10,\"laborCost\":1.5,\"overheadCost\":1,\"costVersion\":\"PC01\",\"tenantId\":1}");
        stateSupport.assertThatState("CO.CostEstimate", "CE-2026-001", "RELEASED");

        apply("ProductionOrderCostDeterminedEvent",
                "{\"orderId\":11,\"orderNo\":\"PP-1\",\"estimateNumber\":\"CE-2026-001\",\"plannedCost\":12500,\"plannedUnitCost\":12.5,\"tenantId\":1}");
        stateSupport.assertThatState("CO.ProductionCost", "PP-1", "DETERMINED");

        apply("SettlementExecutedEvent",
                "{\"orderId\":11,\"orderNumber\":\"PP-1\",\"totalSettled\":12300,\"tenantId\":1}");
        stateSupport.assertThatState("CO.Settlement", "PP-1", "EXECUTED");
        assertThat(metric("co.settled.amount")).isEqualByComparingTo("12300");
    }

    private void apply(String simpleName, String payload) throws Exception {
        String eventType = "com.nexterp.business.controlling.event." + simpleName;
        projector.apply(new EventEnvelope(eventType, "key-" + simpleName, 1L, payload),
                objectMapper.readTree(payload));
    }

    private BigDecimal metric(String key) {
        return metricRepository.findByTenantIdAndMetricKeyAndDimsAndWindow(1L, key, "{}", "total")
                .map(StateMetric::getValue)
                .orElse(BigDecimal.ZERO);
    }
}
