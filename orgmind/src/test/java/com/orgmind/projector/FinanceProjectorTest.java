package com.orgmind.projector;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.orgmind.ingest.EventEnvelope;

/**
 * FI 财务主数据投影测试:公司/成本控制范围/利润中心的状态流转。
 */
@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:orgmind_fi;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.default_schema=public",
        "spring.sql.init.mode=never",
        "spring.rabbitmq.listener.simple.auto-startup=false"
})
class FinanceProjectorTest {

    @Autowired
    private FinanceProjector projector;

    @Autowired
    private TestStateSupport stateSupport;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void masterDataLifecycle() throws Exception {
        apply("FiCompanyCreatedEvent",
                "{\"companyId\":1,\"companyCode\":\"1000\",\"companyName\":\"测试公司\",\"currencyCode\":\"CNY\",\"tenantId\":1}");
        apply("FiCompanyUpdatedEvent",
                "{\"companyId\":1,\"companyCode\":\"1000\",\"companyName\":\"更名公司\",\"tenantId\":1}");
        stateSupport.assertThatState("FI.Company", "1000", "UPDATED");

        apply("FiControllingAreaCreatedEvent",
                "{\"controllingAreaId\":1,\"controllingAreaCode\":\"CA01\",\"controllingAreaName\":\"范围\",\"tenantId\":1}");
        stateSupport.assertThatState("FI.ControllingArea", "CA01", "CREATED");

        apply("FiProfitCenterCreatedEvent",
                "{\"profitCenterId\":1,\"profitCenterCode\":\"PC01\",\"profitCenterName\":\"利润中心\",\"controllingAreaId\":1,\"tenantId\":1}");
        apply("FiProfitCenterDeletedEvent",
                "{\"profitCenterId\":1,\"profitCenterCode\":\"PC01\",\"tenantId\":1}");
        stateSupport.assertThatState("FI.ProfitCenter", "PC01", "DELETED");

        apply("FiCompanyDeletedEvent", "{\"companyId\":1,\"companyCode\":\"1000\",\"tenantId\":1}");
        stateSupport.assertThatState("FI.Company", "1000", "DELETED");
    }

    @Test
    void journalEntryAndOpenItemProjection() throws Exception {
        // 凭证过账(E3:FI 自动记账结果)
        apply("JournalEntryPostedEvent",
                "{\"tenantId\":1,\"fiscalYear\":2026,\"entryId\":88,\"companyCode\":\"1000\",\"totalAmount\":1356.00,\"partnerId\":9}");
        stateSupport.assertThatState("FI.JournalEntry", "JE-88", "POSTED");

        // 未清项清账
        apply("OpenItemClearedEvent",
                "{\"clearedItemIds\":[1,2],\"partnerId\":9,\"openItemType\":\"AR\",\"totalAmount\":1356.00,\"tenantId\":1}");
        stateSupport.assertThatState("FI.OpenItem", "9-AR", "CLEARED");
    }

    private void apply(String simpleName, String payload) throws Exception {
        String eventType = "com.nexterp.business.finance.event." + simpleName;
        projector.apply(new EventEnvelope(eventType, "key-" + simpleName, 1L, payload),
                objectMapper.readTree(payload));
    }
}
