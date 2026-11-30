package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiJournalEntryHdr;
import com.nexterp.business.finance.domain.model.FiPostingRule;
import com.nexterp.business.finance.domain.repository.FiJournalEntryHdrRepository;
import com.nexterp.business.finance.domain.repository.FiJournalEntryItmRepository;
import com.nexterp.business.finance.domain.repository.FiPostingRuleRepository;
import com.nexterp.business.finance.event.JournalEntryPostedEvent;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * 自动记账服务测试 (E3:配置驱动+幂等)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class FiAutoPostingServiceTest {

    @Mock
    private FiPostingRuleRepository postingRuleRepository;

    @Mock
    private FiJournalEntryHdrRepository hdrRepository;

    @Mock
    private FiJournalEntryItmRepository itmRepository;

    @Mock
    private FiOpenItemService openItemService;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private FiAutoPostingService autoPostingService;

    private FiPostingRule rule(int lineItem, String accountCode, String debitCredit,
                               String amountSource, String partnerSource) {
        return FiPostingRule.builder()
                .businessEvent("SD_BILLING")
                .lineItem(lineItem)
                .companyCode("1000")
                .documentTypeCode("RV")
                .accountCode(accountCode)
                .accountName("科目" + accountCode)
                .debitCredit(debitCredit)
                .amountSource(amountSource)
                .partnerSource(partnerSource)
                .itemTextTemplate("开票 {doc}")
                .build();
    }

    private FiAutoPostingService.FiAutoPostingCommand billingCommand() {
        return FiAutoPostingService.FiAutoPostingCommand.builder()
                .businessEvent("SD_BILLING")
                .tenantId(1L)
                .sourceType("SD")
                .sourceDocument("90000001")
                .netValue(new BigDecimal("1000"))
                .taxAmount(new BigDecimal("130"))
                .grossAmount(new BigDecimal("1130"))
                .customerId(10000L)
                .itemRef("90000001")
                .build();
    }

    @Test
    @DisplayName("自动记账 - 规则驱动三行凭证+金额来源映射+AR 开项")
    void testPost_RuleDrivenEntry() {
        when(hdrRepository.findFirstByTenantIdAndSourceTypeAndSourceDocumentAndIsDeletedFalse(
                1L, "SD", "90000001")).thenReturn(Optional.empty());
        when(postingRuleRepository.findByBusinessEventAndTenantIdAndIsDeletedFalseOrderByLineItemAsc(
                "SD_BILLING", 1L)).thenReturn(List.of(
                rule(1, "1122", "D", "GROSS", "EVENT_CUSTOMER"),
                rule(2, "6001", "C", "NET", "NONE"),
                rule(3, "2221", "C", "TAX", "NONE")));
        when(hdrRepository.save(any(FiJournalEntryHdr.class))).thenAnswer(inv -> {
            FiJournalEntryHdr hdr = inv.getArgument(0);
            hdr.setId(500L);
            return hdr;
        });
        when(hdrRepository.findMaxDocumentNumber(any(), any())).thenReturn(null);

        FiJournalEntryHdr result = autoPostingService.post(billingCommand());

        // 三行凭证
        verify(itmRepository, times(3)).save(any());
        assertEquals("1000", result.getCompanyCode());
        assertEquals("POSTED", result.getDocStatus());
        // 借 1130 贷 1130
        assertEquals(0, result.getTotalDebit().compareTo(new BigDecimal("1130")));

        // AR 开项(伙伴行)
        verify(openItemService).createOpenItem(eq(1L), eq("AR"), eq(10000L),
                any(), eq("1000"), any(), eq(new BigDecimal("1130")), any(), eq(500L), eq(1), any());

        // 事件发布
        ArgumentCaptor<Object> captor = ArgumentCaptor.forClass(Object.class);
        verify(eventPublisher).publishEvent(captor.capture());
        assertInstanceOf(JournalEntryPostedEvent.class, captor.getValue());
    }

    @Test
    @DisplayName("自动记账 - 幂等:同来源单据不重复记账")
    void testPost_Idempotent() {
        FiJournalEntryHdr existing = FiJournalEntryHdr.builder().documentNumber("1000000001").build();
        when(hdrRepository.findFirstByTenantIdAndSourceTypeAndSourceDocumentAndIsDeletedFalse(
                1L, "SD", "90000001")).thenReturn(Optional.of(existing));

        FiJournalEntryHdr result = autoPostingService.post(billingCommand());

        assertSame(existing, result);
        verify(itmRepository, never()).save(any());
        verify(openItemService, never()).createOpenItem(any(), any(), any(), any(),
                any(), any(), any(), any(), any(), any(), any());
    }

    @Test
    @DisplayName("自动记账 - 命题验收:改规则科目即生效(配置驱动)")
    void testPost_ChangedRuleAccountTakesEffect() {
        when(hdrRepository.findFirstByTenantIdAndSourceTypeAndSourceDocumentAndIsDeletedFalse(
                1L, "SD", "90000002")).thenReturn(Optional.empty());
        when(hdrRepository.findMaxDocumentNumber(any(), any())).thenReturn(null);
        // 客户改了规则:应收科目从 1122 改为 112201
        when(postingRuleRepository.findByBusinessEventAndTenantIdAndIsDeletedFalseOrderByLineItemAsc(
                "SD_BILLING", 1L)).thenReturn(List.of(
                rule(1, "112201", "D", "GROSS", "EVENT_CUSTOMER"),
                rule(2, "6001", "C", "NET", "NONE"),
                rule(3, "2221", "C", "TAX", "NONE")));
        when(hdrRepository.save(any(FiJournalEntryHdr.class))).thenAnswer(inv -> {
            FiJournalEntryHdr hdr = inv.getArgument(0);
            hdr.setId(501L);
            return hdr;
        });

        FiAutoPostingService.FiAutoPostingCommand command = billingCommand();
        command.setSourceDocument("90000002");
        autoPostingService.post(command);

        ArgumentCaptor<com.nexterp.business.finance.domain.model.FiJournalEntryItm> captor =
                ArgumentCaptor.forClass(com.nexterp.business.finance.domain.model.FiJournalEntryItm.class);
        verify(itmRepository, times(3)).save(captor.capture());
        // 新科目生效,零代码改动
        assertEquals("112201", captor.getAllValues().get(0).getAccountCode());
    }

    @Test
    @DisplayName("自动记账 - DRAFT 模式(GI 待成本)")
    void testPost_DraftMode() {
        when(hdrRepository.findFirstByTenantIdAndSourceTypeAndSourceDocumentAndIsDeletedFalse(
                1L, "SD", "80000001")).thenReturn(Optional.empty());
        when(postingRuleRepository.findByBusinessEventAndTenantIdAndIsDeletedFalseOrderByLineItemAsc(
                "MM_GI", 1L)).thenReturn(List.of(
                rule(1, "6401", "D", "ZERO", "NONE"),
                rule(2, "1405", "C", "ZERO", "NONE")));
        when(hdrRepository.save(any(FiJournalEntryHdr.class))).thenAnswer(inv -> {
            FiJournalEntryHdr hdr = inv.getArgument(0);
            hdr.setId(502L);
            return hdr;
        });
        when(hdrRepository.findMaxDocumentNumber(any(), any())).thenReturn(null);

        FiAutoPostingService.FiAutoPostingCommand command = FiAutoPostingService.FiAutoPostingCommand.builder()
                .businessEvent("MM_GI")
                .tenantId(1L)
                .sourceType("SD")
                .sourceDocument("80000001")
                .draft(true)
                .build();

        FiJournalEntryHdr result = autoPostingService.post(command);

        assertEquals("DRAFT", result.getDocStatus());
        assertFalse(result.getIsPosted());
        // 无伙伴行,不生成开项
        verify(openItemService, never()).createOpenItem(any(), any(), any(), any(),
                any(), any(), any(), any(), any(), any(), any());
    }
}
