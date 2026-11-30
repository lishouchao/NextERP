package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiJournalEntryHdr;
import com.nexterp.business.finance.domain.model.FiJournalEntryItm;
import com.nexterp.business.finance.domain.model.FiPostingRule;
import com.nexterp.business.finance.domain.repository.FiJournalEntryHdrRepository;
import com.nexterp.business.finance.domain.repository.FiJournalEntryItmRepository;
import com.nexterp.business.finance.domain.repository.FiPostingRuleRepository;
import com.nexterp.business.finance.event.JournalEntryPostedEvent;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 自动记账执行服务 —— 配置驱动(业务事件→FiPostingRule→凭证行)
 * 幂等:sourceType+sourceDocument 查重;partnerSource 行同步生成未清项
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FiAutoPostingService {

    private final FiPostingRuleRepository postingRuleRepository;
    private final FiJournalEntryHdrRepository hdrRepository;
    private final FiJournalEntryItmRepository itmRepository;
    private final FiOpenItemService openItemService;
    private final ApplicationEventPublisher eventPublisher;

    /**
     * 自动记账命令
     */
    @Data
    @Builder
    public static class FiAutoPostingCommand {
        private String businessEvent;
        private Long tenantId;
        private String sourceType;
        private String sourceDocument;
        private LocalDate documentDate;
        private BigDecimal netValue;
        private BigDecimal taxAmount;
        private BigDecimal grossAmount;
        private Long customerId;
        private Long vendorId;
        private String itemRef;
        /** 强制 DRAFT(如 GI 待成本补充) */
        private boolean draft;
    }

    /**
     * 执行自动记账(规则驱动)
     *
     * @return 凭证头(幂等命中时返回既有凭证)
     */
    @Transactional(rollbackFor = Exception.class)
    public FiJournalEntryHdr post(FiAutoPostingCommand command) {
        // 幂等:同来源单据已记账直接跳过
        Optional<FiJournalEntryHdr> existing = hdrRepository
                .findFirstByTenantIdAndSourceTypeAndSourceDocumentAndIsDeletedFalse(
                        command.getTenantId(), command.getSourceType(), command.getSourceDocument());
        if (existing.isPresent()) {
            log.info("[自动记账] 幂等跳过: {} {} 已有凭证 {}",
                    command.getSourceType(), command.getSourceDocument(), existing.get().getDocumentNumber());
            return existing.get();
        }

        List<FiPostingRule> rules = postingRuleRepository
                .findByBusinessEventAndTenantIdAndIsDeletedFalseOrderByLineItemAsc(
                        command.getBusinessEvent(), command.getTenantId());
        if (rules.isEmpty()) {
            throw new BusinessException("无自动记账规则: " + command.getBusinessEvent());
        }

        LocalDate postingDate = command.getDocumentDate() != null ? command.getDocumentDate() : LocalDate.now();
        Integer fiscalYear = postingDate.getYear();
        FiPostingRule firstRule = rules.get(0);

        // 凭证头
        FiJournalEntryHdr hdr = FiJournalEntryHdr.builder()
                .tenantId(command.getTenantId())
                .companyCode(firstRule.getCompanyCode())
                .documentNumber(generateDocNumber(fiscalYear, command.getTenantId()))
                .documentTypeCode(firstRule.getDocumentTypeCode())
                .documentDate(postingDate)
                .postingDate(postingDate)
                .fiscalPeriod(postingDate.getMonthValue())
                .currencyCode("CNY")
                .sourceType(command.getSourceType())
                .sourceDocument(command.getSourceDocument())
                .headerText(command.getBusinessEvent() + " 自动记账")
                .build();
        hdr.setFiscalYear(fiscalYear);
        hdr.setDocStatus(command.isDraft() ? "DRAFT" : "POSTED");
        hdr.setIsPosted(!command.isDraft());
        hdr.setIsReversed(false);
        hdr.setCreatedAt(LocalDateTime.now());
        hdr = hdrRepository.save(hdr);

        // 凭证行(规则逐行)
        BigDecimal totalDebit = BigDecimal.ZERO;
        BigDecimal totalCredit = BigDecimal.ZERO;
        BigDecimal partnerAmount = BigDecimal.ZERO;
        Long partnerId = null;
        String partnerType = null;

        for (FiPostingRule rule : rules) {
            BigDecimal amount = resolveAmount(rule.getAmountSource(), command);

            // 伙伴行:构建时直接带 partner 维度(供未清项)
            Long rowPartnerId = null;
            String rowPartnerType = null;
            if ("EVENT_CUSTOMER".equals(rule.getPartnerSource()) && command.getCustomerId() != null) {
                rowPartnerId = command.getCustomerId();
                rowPartnerType = "C";
            } else if ("EVENT_VENDOR".equals(rule.getPartnerSource()) && command.getVendorId() != null) {
                rowPartnerId = command.getVendorId();
                rowPartnerType = "V";
            }

            FiJournalEntryItm itm = FiJournalEntryItm.builder()
                    .fiscalYear(fiscalYear)
                    .tenantId(command.getTenantId())
                    .headerId(hdr.getId())
                    .lineItem(rule.getLineItem())
                    .accountCode(rule.getAccountCode())
                    .accountId(rule.getAccountId())
                    .accountName(rule.getAccountName())
                    .debitCredit(rule.getDebitCredit())
                    .amount(amount)
                    .currencyCode("CNY")
                    .partnerId(rowPartnerId)
                    .partnerType(rowPartnerType)
                    .itemText(renderItemText(rule.getItemTextTemplate(), command))
                    .build();
            itmRepository.save(itm);

            if ("D".equals(rule.getDebitCredit())) {
                totalDebit = totalDebit.add(amount);
            } else {
                totalCredit = totalCredit.add(amount);
            }

            if (rowPartnerId != null) {
                partnerId = rowPartnerId;
                partnerType = rowPartnerType;
                partnerAmount = amount;
            }
        }

        hdr.setTotalDebit(totalDebit);
        hdr.setTotalCredit(totalCredit);
        hdr.setPostedBy("AUTO");
        hdr.setPostedAt(LocalDateTime.now());
        hdrRepository.save(hdr);

        // 未清项(伙伴行)
        if (partnerId != null) {
            openItemService.createOpenItem(command.getTenantId(),
                    "C".equals(partnerType) ? "AR" : "AP",
                    partnerId, null, hdr.getCompanyCode(), "CNY", partnerAmount,
                    fiscalYear, hdr.getId(), rules.stream()
                            .filter(r -> !"NONE".equals(r.getPartnerSource())).findFirst()
                            .map(FiPostingRule::getLineItem).orElse(1),
                    postingDate);
        }

        eventPublisher.publishEvent(new JournalEntryPostedEvent(
                command.getTenantId(), fiscalYear, hdr.getId(), hdr.getCompanyCode(),
                totalDebit, partnerId));

        log.info("[自动记账] {} → 凭证 {} (借 {} / 贷 {})",
                command.getBusinessEvent(), hdr.getDocumentNumber(), totalDebit, totalCredit);
        return hdr;
    }

    private BigDecimal resolveAmount(String amountSource, FiAutoPostingCommand command) {
        return switch (amountSource) {
            case "NET" -> nvl(command.getNetValue());
            case "TAX" -> nvl(command.getTaxAmount());
            case "GROSS" -> nvl(command.getGrossAmount());
            case "ZERO" -> BigDecimal.ZERO;
            default -> BigDecimal.ZERO;
        };
    }

    private String renderItemText(String template, FiAutoPostingCommand command) {
        if (template == null) {
            return null;
        }
        return template.replace("{doc}",
                command.getItemRef() != null ? command.getItemRef() : command.getSourceDocument());
    }

    private String generateDocNumber(Integer fiscalYear, Long tenantId) {
        String max = hdrRepository.findMaxDocumentNumber(fiscalYear, tenantId);
        if (max == null) {
            return "1000000001";
        }
        return String.valueOf(Long.parseLong(max) + 1);
    }

    private BigDecimal nvl(BigDecimal value) {
        return value != null ? value : BigDecimal.ZERO;
    }
}
