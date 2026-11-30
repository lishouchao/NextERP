package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiJournalEntryItm;
import com.nexterp.business.finance.domain.model.FiOpenItem;
import com.nexterp.business.finance.domain.repository.FiJournalEntryItmRepository;
import com.nexterp.business.finance.domain.repository.FiOpenItemRepository;
import com.nexterp.business.finance.event.OpenItemClearedEvent;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * 未清项服务测试 (E3:清账+账龄)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class FiOpenItemServiceTest {

    @Mock
    private FiOpenItemRepository openItemRepository;

    @Mock
    private FiJournalEntryItmRepository itmRepository;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private FiOpenItemService openItemService;

    @Test
    @DisplayName("清账 - 回写凭证行三字段+开项 CLEARED+发事件")
    void testClearItems() {
        FiJournalEntryItm itm = FiJournalEntryItm.builder().build();
        when(itmRepository.findByFiscalYearAndHeaderIdAndLineItemAndTenantIdAndIsDeletedFalse(
                2026, 500L, 1, 1L)).thenReturn(Optional.of(itm));

        FiOpenItem openItem = FiOpenItem.builder()
                .openItemType("AR")
                .partnerId(10000L)
                .amount(new BigDecimal("1130"))
                .clearingStatus("OPEN")
                .build();
        openItem.setId(9L);
        when(openItemRepository.findByTenantIdAndRefFiscalYearAndRefEntryIdAndRefLineItemAndIsDeletedFalse(
                1L, 2026, 500L, 1)).thenReturn(Optional.of(openItem));

        openItemService.clearItems(1L,
                List.of(FiOpenItemService.OpenItemRef.builder()
                        .refFiscalYear(2026).refEntryId(500L).refLineItem(1).build()),
                2026, 999L);

        // 凭证行清账三字段回写
        assertEquals(999L, itm.getClearingDocId());
        assertNotNull(itm.getClearingDate());
        // 开项状态
        assertEquals("CLEARED", openItem.getClearingStatus());
        // 事件
        ArgumentCaptor<Object> captor = ArgumentCaptor.forClass(Object.class);
        verify(eventPublisher).publishEvent(captor.capture());
        OpenItemClearedEvent event = (OpenItemClearedEvent) captor.getValue();
        assertEquals(List.of(9L), event.clearedItemIds());
        assertEquals(0, event.totalAmount().compareTo(new BigDecimal("1130")));
    }

    @Test
    @DisplayName("账龄 - 四桶聚合(35/75/100 天前)")
    void testAgingBuckets() {
        LocalDate asOf = LocalDate.of(2026, 11, 30);
        FiOpenItem b20 = openItem(10000L, "100", 20);
        FiOpenItem b35 = openItem(10000L, "200", 35);
        FiOpenItem b75 = openItem(10000L, "300", 75);
        FiOpenItem b100 = openItem(10000L, "400", 100);

        when(openItemRepository.findByTenantIdAndOpenItemTypeAndClearingStatusAndIsDeletedFalse(
                1L, "AR", "OPEN")).thenReturn(List.of(b20, b35, b75, b100));

        List<Map<String, Object>> aging = openItemService.getAging(1L, "AR", asOf);

        assertEquals(1, aging.size());
        Map<String, Object> bucket = aging.get(0);
        assertEquals(0, ((BigDecimal) bucket.get("bucket0to30")).compareTo(new BigDecimal("100")));
        assertEquals(0, ((BigDecimal) bucket.get("bucket31to60")).compareTo(new BigDecimal("200")));
        assertEquals(0, ((BigDecimal) bucket.get("bucket61to90")).compareTo(new BigDecimal("300")));
        assertEquals(0, ((BigDecimal) bucket.get("bucket90plus")).compareTo(new BigDecimal("400")));
        assertEquals(0, ((BigDecimal) bucket.get("total")).compareTo(new BigDecimal("1000")));
    }

    private FiOpenItem openItem(Long partnerId, String amount, int daysAgo) {
        return FiOpenItem.builder()
                .openItemType("AR")
                .partnerId(partnerId)
                .amount(new BigDecimal(amount))
                .clearingStatus("OPEN")
                .documentDate(LocalDate.of(2026, 11, 30).minusDays(daysAgo))
                .dueDate(LocalDate.of(2026, 11, 30).minusDays(daysAgo))
                .build();
    }
}
