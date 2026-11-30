package com.nexterp.business.finance.application.migration;

import com.nexterp.business.finance.domain.model.FiChartOfAccounts;
import com.nexterp.business.finance.domain.model.FiGlAccount;
import com.nexterp.business.finance.domain.model.FinAccount;
import com.nexterp.business.finance.domain.model.FinVoucher;
import com.nexterp.business.finance.domain.repository.FiChartOfAccountsRepository;
import com.nexterp.business.finance.domain.repository.FiGlAccountRepository;
import com.nexterp.business.finance.domain.repository.FiProfitCenterRepository;
import com.nexterp.business.finance.domain.repository.FinAccountRepository;
import com.nexterp.business.finance.domain.repository.FinVoucherRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Fin → Fi 科目轨迁移器 (M0.5 双轨收敛)
 * 幂等:FiGlAccount.sourceFinAccountId 唯一定位,重复执行跳过已迁移科目
 * FinVoucherEntry 补 tenant_id 回填(按关联凭证取租户)
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FinAccountToFiGlAccountMigrator implements ApplicationRunner {

    private final FinAccountRepository finAccountRepository;
    private final FiGlAccountRepository fiGlAccountRepository;
    private final FiChartOfAccountsRepository chartOfAccountsRepository;
    private final FinVoucherRepository finVoucherRepository;
    private final FiProfitCenterRepository profitCenterRepository;

    @PersistenceContext
    private EntityManager entityManager;

    private static final Map<Integer, String> ACCOUNT_TYPE_MAP = Map.of(
            1, "AS",
            2, "LI",
            3, "EQ",
            4, "EX",
            5, "RE");

    private static final Map<Integer, String> DIRECTION_MAP = Map.of(1, "D", 2, "C");

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void run(ApplicationArguments args) {
        migrateVoucherEntryTenantIds();
        migrateAccounts();
    }

    /**
     * FinVoucherEntry 补 tenant_id(历史数据按关联凭证回填,经 FinVoucher 级联)
     */
    private void migrateVoucherEntryTenantIds() {
        int fixed = 0;
        List<FinVoucher> vouchers = finVoucherRepository.findAll();
        for (FinVoucher voucher : vouchers) {
            boolean orphan = voucher.getEntries().stream()
                    .anyMatch(e -> e.getTenantId() == null);
            if (orphan && voucher.getTenantId() != null) {
                voucher.getEntries().forEach(e -> e.setTenantId(voucher.getTenantId()));
                finVoucherRepository.save(voucher);
                fixed++;
            }
        }
        if (fixed > 0) {
            log.info("[M0.5迁移] FinVoucherEntry 补租户回填完成: {} 张凭证", fixed);
        }
        entityManager.flush();
        entityManager.clear();
    }

    /**
     * FinAccount → FiGlAccount 单向复制
     */
    private void migrateAccounts() {
        Map<Long, List<FinAccount>> byTenant = new HashMap<>();
        for (FinAccount finAccount : finAccountRepository.findAll()) {
            if (Boolean.TRUE.equals(finAccount.getIsDeleted())) {
                continue;
            }
            byTenant.computeIfAbsent(finAccount.getTenantId(), k -> new java.util.ArrayList<>()).add(finAccount);
        }

        for (Map.Entry<Long, List<FinAccount>> entry : byTenant.entrySet()) {
            Long tenantId = entry.getKey();
            List<FinAccount> accounts = entry.getValue();

            FiChartOfAccounts coa = ensureDefaultChartOfAccounts(tenantId);

            int migrated = 0;
            int skipped = 0;
            for (FinAccount finAccount : accounts) {
                if (fiGlAccountRepository.existsBySourceFinAccountIdAndTenantIdAndIsDeletedFalse(
                        finAccount.getId(), tenantId)) {
                    skipped++;
                    continue;
                }

                String accountType = ACCOUNT_TYPE_MAP.get(finAccount.getAccountType());
                if (accountType == null) {
                    log.warn("[M0.5迁移] 跳过未知科目类型: finAccountId={}, type={}",
                            finAccount.getId(), finAccount.getAccountType());
                    skipped++;
                    continue;
                }

                if (finAccount.getAccountCode() == null || finAccount.getAccountCode().length() > 10) {
                    log.warn("[M0.5迁移] 跳过超长科目编码(需人工裁决): finAccountId={}, code={}",
                            finAccount.getId(), finAccount.getAccountCode());
                    skipped++;
                    continue;
                }

                FiGlAccount glAccount = FiGlAccount.builder()
                        .coaId(coa.getId())
                        .accountCode(finAccount.getAccountCode())
                        .accountName(finAccount.getAccountName())
                        .accountType(accountType)
                        .auxiliaryType(finAccount.getAuxiliaryType())
                        .sourceFinAccountId(finAccount.getId())
                        .parentId(mapParentId(finAccount.getParentId(), tenantId, coa))
                        .accountLevel(finAccount.getAccountLevel())
                        .isLeaf(Boolean.TRUE.equals(finAccount.getIsLeaf()))
                        .isCash(Boolean.TRUE.equals(finAccount.getIsCash()))
                        .isBank(Boolean.TRUE.equals(finAccount.getIsBank()))
                        .isQuantity(Boolean.TRUE.equals(finAccount.getIsQuantity()))
                        .quantityUnit(truncate(finAccount.getQuantityUnit(), 3))
                        .isForeignCurrency(Boolean.TRUE.equals(finAccount.getIsForeignCurrency()))
                        .currencyCode(truncate(finAccount.getCurrency(), 3))
                        .balanceIndicator(DIRECTION_MAP.get(finAccount.getAccountDirection()))
                        .isPostable(finAccount.getStatus() != null && finAccount.getStatus() == 1)
                        .tenantId(tenantId)
                        .build();
                fiGlAccountRepository.save(glAccount);
                migrated++;
            }

            if (migrated > 0) {
                log.info("[M0.5迁移] tenant={} FinAccount→FiGlAccount 迁移完成: 源 {} 条, 迁移 {} 条, 跳过 {} 条",
                        tenantId, accounts.size(), migrated, skipped);
            }
        }
    }

    /**
     * 每租户确保存在缺省科目表
     */
    private FiChartOfAccounts ensureDefaultChartOfAccounts(Long tenantId) {
        return chartOfAccountsRepository.findByCoaCodeAndTenantIdAndIsDeletedFalse("1000", tenantId)
                .orElseGet(() -> {
                    FiChartOfAccounts coa = FiChartOfAccounts.builder()
                            .coaCode("1000")
                            .coaName("缺省科目表")
                            .tenantId(tenantId)
                            .build();
                    FiChartOfAccounts saved = chartOfAccountsRepository.save(coa);
                    log.info("[M0.5迁移] tenant={} 创建缺省科目表 id={}", tenantId, saved.getId());
                    return saved;
                });
    }

    /**
     * Fin 父科目ID → Fi 父科目ID 映射(同批迁移中按 sourceFinAccountId 反查)
     */
    private Long mapParentId(Long finParentId, Long tenantId, FiChartOfAccounts coa) {
        if (finParentId == null) {
            return null;
        }
        return fiGlAccountRepository
                .findBySourceFinAccountIdAndTenantIdAndIsDeletedFalse(finParentId, tenantId)
                .map(gl -> gl.getId())
                .orElse(null);
    }

    private String truncate(String value, int maxLength) {
        if (value == null || value.length() <= maxLength) {
            return value;
        }
        return value.substring(0, maxLength);
    }
}
