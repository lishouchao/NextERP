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
 * PP 生产计划投影测试:主数据、订单状态、工序在制(WIP)指标。
 */
@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:orgmind_pp;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.default_schema=public",
        "spring.sql.init.mode=never",
        "spring.rabbitmq.listener.simple.auto-startup=false"
})
class ProductionProjectorTest {

    @Autowired
    private ProductionProjector projector;

    @Autowired
    private StateMetricRepository metricRepository;

    @Autowired
    private TestStateSupport stateSupport;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void productionFlowProjectsStatesAndWip() throws Exception {
        // 主数据
        apply("BomCreatedEvent", "{\"bomId\":1,\"bomCode\":\"BOM-1\",\"productId\":2,\"tenantId\":1}");
        apply("RoutingCreatedEvent", "{\"routingId\":1,\"routingCode\":\"RT-1\",\"productId\":2,\"tenantId\":1}");
        stateSupport.assertThatState("PP.Bom", "BOM-1", "CREATED");
        stateSupport.assertThatState("PP.Routing", "RT-1", "CREATED");

        // 生产订单:创建 + 状态变更(状态码原样 S{newStatus})
        apply("ProductionOrderCreatedEvent",
                "{\"orderId\":11,\"orderNo\":\"PP-1\",\"orderType\":1,\"productId\":2,\"tenantId\":1,\"plannedQty\":100}");
        stateSupport.assertThatState("PP.ProductionOrder", "PP-1", "CREATED");
        apply("ProductionOrderStatusChangedEvent",
                "{\"orderId\":11,\"orderNo\":\"PP-1\",\"oldStatus\":1,\"newStatus\":2,\"tenantId\":1}");
        stateSupport.assertThatState("PP.ProductionOrder", "PP-1", "S2");

        // 工序开工:工序 RUNNING、订单 IN_PROGRESS、WIP +1
        apply("OperationStartedEvent",
                "{\"operationId\":21,\"productionOrderId\":11,\"sequenceNo\":10,\"processCode\":\"CUT\",\"workCenterId\":3,\"workerId\":7,\"tenantId\":1}");
        stateSupport.assertThatState("PP.Operation", "PP-1-10", "RUNNING");
        stateSupport.assertThatState("PP.ProductionOrder", "PP-1", "IN_PROGRESS");
        assertThat(metric("pp.wip.count")).isEqualByComparingTo("1");

        // 第二道工序开工:WIP = 2
        apply("OperationStartedEvent",
                "{\"operationId\":22,\"productionOrderId\":11,\"sequenceNo\":20,\"processCode\":\"WELD\",\"workCenterId\":4,\"workerId\":8,\"tenantId\":1}");
        assertThat(metric("pp.wip.count")).isEqualByComparingTo("2");

        // 工序完工:WIP 回落,工序 COMPLETED
        apply("OperationCompletedEvent",
                "{\"operationId\":21,\"productionOrderId\":11,\"sequenceNo\":10,\"processCode\":\"CUT\",\"completedQty\":100,\"qualifiedQty\":98,\"scrappedQty\":2,\"tenantId\":1}");
        stateSupport.assertThatState("PP.Operation", "PP-1-10", "COMPLETED");
        assertThat(metric("pp.wip.count")).isEqualByComparingTo("1");
    }

    private void apply(String simpleName, String payload) throws Exception {
        String eventType = "com.nexterp.business.production.event." + simpleName;
        projector.apply(new EventEnvelope(eventType, "key-" + simpleName, 1L, payload),
                objectMapper.readTree(payload));
    }

    private BigDecimal metric(String key) {
        return metricRepository.findByTenantIdAndMetricKeyAndDimsAndWindow(1L, key, "{}", "total")
                .map(StateMetric::getValue)
                .orElse(BigDecimal.ZERO);
    }
}
