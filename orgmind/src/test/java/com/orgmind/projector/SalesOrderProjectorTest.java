package com.orgmind.projector;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.orgmind.ingest.EventEnvelope;
import com.orgmind.state.StateEntity;
import com.orgmind.state.StateEntityRepository;
import com.orgmind.state.StateMetric;
import com.orgmind.state.StateMetricRepository;

/**
 * SD 销售订单投影测试:状态机转移 + backlog/billed 指标(docs/14 §4.1)。
 */
@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:orgmind_sd;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.default_schema=public",
        "spring.sql.init.mode=never",
        "spring.rabbitmq.listener.simple.auto-startup=false"
})
class SalesOrderProjectorTest {

    @Autowired
    private SalesOrderProjector projector;

    @Autowired
    private StateEntityRepository stateRepository;

    @Autowired
    private StateMetricRepository metricRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void salesOrderLifecycleProjectsStatusAndMetrics() throws Exception {
        // 1. 创建 → CREATED,backlog +1000
        apply("SalesOrderCreatedEvent", "{\"orderId\":1,\"orderNumber\":\"SO-1\",\"tenantId\":1,\"netValue\":1000}");
        assertState("SO-1", "CREATED", 1);
        assertThat(metric("sd.backlog.amount")).isEqualByComparingTo("1000");

        // 2. 审批通过 → APPROVED
        apply("SalesOrderApprovedEvent", "{\"orderId\":1,\"orderNumber\":\"SO-1\",\"tenantId\":1,\"netValue\":1000}");
        assertState("SO-1", "APPROVED", 2);

        // 3. 发货过账(生产端已丰富 orderNumber/orderNetValue)→ backlog -1000
        apply("GoodsIssuePostedEvent", "{\"deliveryNumber\":\"DN-1\",\"tenantId\":1,\"orderId\":1,\"orderNumber\":\"SO-1\",\"orderNetValue\":1000}");
        assertThat(metric("sd.backlog.amount")).isEqualByComparingTo("0");
        assertState("SO-1", "ISSUED", 3);

        // 4. 开票过账 → POSTED,billed +1000
        apply("BillingPostedEvent", "{\"billingNumber\":\"BI-1\",\"tenantId\":1,\"netValue\":1000,\"orderId\":1,\"orderNumber\":\"SO-1\"}");
        assertState("SO-1", "POSTED", 4);
        assertThat(metric("sd.billed.amount")).isEqualByComparingTo("1000");
    }

    @Test
    void rejectedOrderReleasesBacklog() throws Exception {
        apply("SalesOrderCreatedEvent", "{\"orderNumber\":\"SO-2\",\"tenantId\":1,\"netValue\":500}");
        apply("SalesOrderRejectedEvent", "{\"orderNumber\":\"SO-2\",\"tenantId\":1,\"netValue\":500}");
        assertState("SO-2", "REJECTED", 2);
    }

    private void apply(String simpleName, String payload) throws Exception {
        String eventType = "com.nexterp.business.sales.event." + simpleName;
        projector.apply(
                new EventEnvelope(eventType, "key-" + simpleName, 1L, payload),
                objectMapper.readTree(payload));
    }

    private void assertState(String key, String status, long version) {
        Optional<StateEntity> entity = stateRepository.findByTenantIdAndEntityTypeAndEntityKey(1L, "SD.SalesOrder", key);
        assertThat(entity).as("实体状态应存在: " + key).isPresent();
        assertThat(entity.get().getStatus()).isEqualTo(status);
        assertThat(entity.get().getVersion()).isEqualTo(version);
    }

    private BigDecimal metric(String key) {
        return metricRepository.findByTenantIdAndMetricKeyAndDimsAndWindow(1L, key, "{}", "total")
                .map(StateMetric::getValue)
                .orElse(BigDecimal.ZERO);
    }
}
