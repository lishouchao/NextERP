package com.nexterp.business.controlling.application.service;

import com.nexterp.business.controlling.domain.model.CoInternalOrder;
import com.nexterp.business.controlling.domain.model.CoLineItem;
import com.nexterp.business.controlling.domain.model.CoSettlementRule;
import com.nexterp.business.controlling.domain.repository.CoInternalOrderRepository;
import com.nexterp.business.controlling.event.SettlementExecutedEvent;
import com.nexterp.shared.core.exception.BusinessException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * 内部订单结算执行器测试 (E3)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class CoSettlementServiceTest {

    @Mock
    private CoInternalOrderRepository internalOrderRepository;

    @Mock
    private com.nexterp.business.controlling.domain.repository.CoCostElementRepository costElementRepository;

    @Mock
    private CoLineItemService lineItemService;

    @Spy
    private CoObjectNrService objectNrService = new CoObjectNrService();

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private CoSettlementService settlementService;

    private CoInternalOrder order(String settlementType, String actual, String allocated,
                                  List<CoSettlementRule> rules) {
        CoInternalOrder order = CoInternalOrder.builder()
                .orderNumber("60000123")
                .orderStatus("02")
                .settlementType(settlementType)
                .actualCost(new BigDecimal(actual))
                .allocatedAmount(new BigDecimal(allocated))
                .settlementRules(rules)
                .build();
        order.setId(1L);
        return order;
    }

    private CoSettlementRule rule(String receiverType, String receiverCode, String percentage) {
        return CoSettlementRule.builder()
                .receiverType(receiverType)
                .receiverCode(receiverCode)
                .settlementPercentage(percentage != null ? new BigDecimal(percentage) : null)
                .settlementCostElementCode("2211001")
                .build();
    }

    @Test
    @DisplayName("结算 - 比例 60/40 展开双行 COEP+allocatedAmount 对平")
    void testExecuteSettlement_PercentageSplit() {
        CoInternalOrder order = order("01", "1000", "0",
                List.of(rule("01", "CC1000", "60"), rule("01", "CC2000", "40")));
        when(internalOrderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(lineItemService.post(any(CoLineItem.class))).thenAnswer(inv -> {
            CoLineItem li = inv.getArgument(0);
            li.setId(System.nanoTime());
            return li;
        });

        SettlementExecutedEvent event = settlementService.executeSettlement(1L, 1L);

        assertEquals(0, event.totalSettled().compareTo(new BigDecimal("1000")));
        assertEquals(2, event.receivers().size());
        assertEquals(0, event.receivers().get(0).amount().compareTo(new BigDecimal("600")));
        assertEquals(0, event.receivers().get(1).amount().compareTo(new BigDecimal("400")));
        // allocatedAmount 对平
        assertEquals(0, order.getAllocatedAmount().compareTo(new BigDecimal("1000")));
        // 双行 COEP×2 接收方=4 行
        ArgumentCaptor<CoLineItem> captor = ArgumentCaptor.forClass(CoLineItem.class);
        verify(lineItemService, times(4)).post(captor.capture());
        List<CoLineItem> lines = captor.getAllValues();
        // 贷订单+借接收方成对
        assertEquals("OR/60000123", lines.get(0).getObjNr());
        assertEquals("C", lines.get(0).getDebitCredit());
        assertEquals("CC/CC1000", lines.get(1).getObjNr());
        assertEquals("D", lines.get(1).getDebitCredit());
        verify(eventPublisher).publishEvent(any(SettlementExecutedEvent.class));
    }

    @Test
    @DisplayName("结算 - 无余额拒绝")
    void testExecuteSettlement_NoPending() {
        CoInternalOrder order = order("01", "500", "500", List.of(rule("01", "CC1000", "100")));
        when(internalOrderRepository.findById(1L)).thenReturn(Optional.of(order));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> settlementService.executeSettlement(1L, 1L));
        assertTrue(ex.getMessage().contains("无待结算余额"));
    }

    @Test
    @DisplayName("结算 - 状态不允许拒绝(创建态)")
    void testExecuteSettlement_InvalidStatus() {
        CoInternalOrder order = order("01", "1000", "0", List.of(rule("01", "CC1000", "100")));
        order.setOrderStatus("01");
        when(internalOrderRepository.findById(1L)).thenReturn(Optional.of(order));

        assertThrows(BusinessException.class, () -> settlementService.executeSettlement(1L, 1L));
    }

    @Test
    @DisplayName("结算 - 金额型末条截断")
    void testExecuteSettlement_AmountTypeTruncated() {
        CoInternalOrder order = order("02", "1000", "0", List.of(
                ruleAmount("01", "CC1000", "700"), ruleAmount("01", "CC2000", "800")));
        when(internalOrderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(lineItemService.post(any(CoLineItem.class))).thenAnswer(inv -> inv.getArgument(0));

        SettlementExecutedEvent event = settlementService.executeSettlement(1L, 1L);

        // 700 + 截断 300
        assertEquals(0, event.receivers().get(0).amount().compareTo(new BigDecimal("700")));
        assertEquals(0, event.receivers().get(1).amount().compareTo(new BigDecimal("300")));
    }

    private CoSettlementRule ruleAmount(String receiverType, String receiverCode, String amount) {
        return CoSettlementRule.builder()
                .receiverType(receiverType)
                .receiverCode(receiverCode)
                .settlementAmount(new BigDecimal(amount))
                .settlementCostElementCode("2211001")
                .build();
    }
}
