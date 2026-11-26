package com.orgmind.ingest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

/**
 * 入湖幂等性测试(验收 A4):重复事件只记账/投影一次。
 */
@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:orgmind_ingest;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.default_schema=public",
        "spring.sql.init.mode=never",
        "spring.rabbitmq.listener.simple.auto-startup=false"
})
class IngestServiceTest {

    @Autowired
    private IngestService ingestService;

    @MockBean
    private com.orgmind.projector.ProjectorDispatcher projectorDispatcher;

    @Test
    void duplicateEventIsIngestedOnlyOnce() {
        EventEnvelope envelope = new EventEnvelope(
                "com.nexterp.business.sales.event.SalesOrderCreatedEvent",
                "SO-0001",
                1L,
                "{\"orderId\":1,\"orderNumber\":\"SO-0001\",\"orderType\":\"OR\",\"tenantId\":1,\"netValue\":1000}");

        boolean first = ingestService.ingest(envelope);
        boolean second = ingestService.ingest(envelope);

        assertThat(first).as("首次入湖应成功").isTrue();
        assertThat(second).as("重复事件应被跳过").isFalse();
        verify(projectorDispatcher, times(1)).dispatch(any());
    }
}
