package com.nexterp.business.finance.application.config;

import com.nexterp.business.finance.domain.model.FiLedger;
import com.nexterp.business.finance.domain.model.FiPostingRule;
import com.nexterp.business.finance.domain.repository.FiLedgerRepository;
import com.nexterp.business.finance.domain.repository.FiPostingRuleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 自动记账规则种子数据 (E3)
 * 预置四套规则(科目与历史硬编码一致,行为无缝迁移)+ 0L 主账
 * 幂等:按 businessEvent 已存在跳过
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FiPostingRuleSeedData implements ApplicationRunner {

    public static final long DEFAULT_TENANT_ID = 1L;

    private final FiPostingRuleRepository postingRuleRepository;
    private final FiLedgerRepository ledgerRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void run(ApplicationArguments args) {
        seedLedger();
        seedRules();
    }

    private void seedLedger() {
        if (ledgerRepository.existsByLedgerCodeAndTenantIdAndIsDeletedFalse("0L", DEFAULT_TENANT_ID)) {
            return;
        }
        ledgerRepository.save(FiLedger.builder()
                .ledgerCode("0L")
                .ledgerName("主导分类账")
                .isLeading(true)
                .status(1)
                .tenantId(DEFAULT_TENANT_ID)
                .build());
        log.info("[FI种子] 分类账 0L 已就绪");
    }

    private void seedRules() {
        // SD_BILLING: 借 1122 应收(GROSS+客户) / 贷 6001 收入(NET) / 贷 2221 销项税(TAX)
        upsertRule("SD_BILLING", 1, "RV", "1122", 1001L, "应收账款", "D", "GROSS",
                "EVENT_CUSTOMER", "SD开票 - 应收 {doc}");
        upsertRule("SD_BILLING", 2, "RV", "6001", 6001L, "主营业务收入", "C", "NET",
                "NONE", "SD开票 - 收入 {doc}");
        upsertRule("SD_BILLING", 3, "RV", "2221", 2221L, "应交税费-销项税", "C", "TAX",
                "NONE", "SD开票 - 销项税 {doc}");

        // MM_GR: 借 1401 原材料 / 贷 1402 GR/IR (各 GROSS)
        upsertRule("MM_GR", 1, "WE", "1401", 1401L, "原材料", "D", "GROSS",
                "NONE", "MM收货 - 库存增加 {doc}");
        upsertRule("MM_GR", 2, "WE", "1402", 1402L, "GR/IR 清算", "C", "GROSS",
                "NONE", "MM收货 - GR/IR {doc}");

        // MM_INVOICE: 借 1402 GR/IR / 贷 2202 应付(GROSS+供应商)
        upsertRule("MM_INVOICE", 1, "RE", "1402", 1402L, "GR/IR 清算", "D", "GROSS",
                "NONE", "MM发票 - GR/IR {doc}");
        upsertRule("MM_INVOICE", 2, "RE", "2202", 2202L, "应付账款", "C", "GROSS",
                "EVENT_VENDOR", "MM发票 - 应付 {doc}");

        // MM_GI: 借 6401 主营业务成本 / 贷 1405 库存商品 (各 ZERO,DRAFT 待成本回写)
        upsertRule("MM_GI", 1, "WE", "6401", 6401L, "主营业务成本", "D", "ZERO",
                "NONE", "SD发货 - 成本 {doc}");
        upsertRule("MM_GI", 2, "WE", "1405", 1405L, "库存商品", "C", "ZERO",
                "NONE", "SD发货 - 库存 {doc}");
    }

    private void upsertRule(String businessEvent, int lineItem, String docType,
                            String accountCode, Long accountId, String accountName,
                            String debitCredit, String amountSource, String partnerSource,
                            String itemTextTemplate) {
        if (postingRuleRepository.existsByBusinessEventAndTenantIdAndIsDeletedFalse(
                businessEvent, DEFAULT_TENANT_ID)) {
            // 事件级幂等(粗粒度足够:种子只在首次补齐)
            return;
        }
        postingRuleRepository.save(FiPostingRule.builder()
                .businessEvent(businessEvent)
                .lineItem(lineItem)
                .companyCode("1000")
                .documentTypeCode(docType)
                .accountCode(accountCode)
                .accountId(accountId)
                .accountName(accountName)
                .debitCredit(debitCredit)
                .amountSource(amountSource)
                .partnerSource(partnerSource)
                .itemTextTemplate(itemTextTemplate)
                .tenantId(DEFAULT_TENANT_ID)
                .build());
        log.info("[FI种子] 规则 {}-{} ({} {}) 已就绪", businessEvent, lineItem, debitCredit, accountCode);
    }
}
