package com.nexterp.engine.payroll.application.config;

import com.nexterp.engine.payroll.domain.model.HrTaxBracket;
import com.nexterp.engine.payroll.domain.model.HrTaxDeductionConfig;
import com.nexterp.engine.payroll.domain.repository.HrTaxBracketRepository;
import com.nexterp.engine.payroll.domain.repository.HrTaxDeductionConfigRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 薪资引擎种子数据 (E4):2026 年个税七级税率表 + 专项附加扣除标准
 * 幂等:按年份/类型已存在跳过
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PayrollSeedData implements ApplicationRunner {

    public static final long DEFAULT_TENANT_ID = 1L;
    public static final int DEFAULT_TAX_YEAR = 2026;

    private final HrTaxBracketRepository taxBracketRepository;
    private final HrTaxDeductionConfigRepository taxDeductionConfigRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void run(ApplicationArguments args) {
        seedTaxBrackets();
        seedTaxDeductions();
    }

    private void seedTaxBrackets() {
        if (!taxBracketRepository
                .findByTaxYearAndTenantIdAndIsDeletedFalseOrderByBracketLevelAsc(DEFAULT_TAX_YEAR, DEFAULT_TENANT_ID)
                .isEmpty()) {
            return;
        }
        // 年度综合所得税率表(月度换算简化;累计预扣列后续)
        taxBracketRepository.save(bracket(1, "0", "36000", "3", "0"));
        taxBracketRepository.save(bracket(2, "36000", "144000", "10", "2520"));
        taxBracketRepository.save(bracket(3, "144000", "300000", "20", "16920"));
        taxBracketRepository.save(bracket(4, "300000", "420000", "25", "31920"));
        taxBracketRepository.save(bracket(5, "420000", "660000", "30", "52920"));
        taxBracketRepository.save(bracket(6, "660000", "960000", "35", "85920"));
        taxBracketRepository.save(bracket(7, "960000", null, "45", "181920"));
        log.info("[薪资种子] 个税税率表 {} 七级已就绪", DEFAULT_TAX_YEAR);
    }

    private HrTaxBracket bracket(int level, String lower, String upper, String rate, String quickDeduction) {
        return HrTaxBracket.builder()
                .taxYear(DEFAULT_TAX_YEAR)
                .bracketLevel(level)
                .lowerBound(new BigDecimal(lower))
                .upperBound(upper != null ? new BigDecimal(upper) : null)
                .rate(new BigDecimal(rate))
                .quickDeduction(new BigDecimal(quickDeduction))
                .tenantId(DEFAULT_TENANT_ID)
                .build();
    }

    private void seedTaxDeductions() {
        LocalDate from = LocalDate.of(2026, 1, 1);
        LocalDate to = LocalDate.of(9999, 12, 31);
        seedDeduction(1, "子女教育", "2000", from, to);
        seedDeduction(2, "继续教育", "400", from, to);
        seedDeduction(3, "大病医疗", "0", from, to); // 年限额 80000,按年汇算
        seedDeduction(4, "住房贷款利息", "1000", from, to);
        seedDeduction(5, "住房租金", "1500", from, to);
        seedDeduction(6, "赡养老人", "3000", from, to);
        seedDeduction(7, "3岁以下婴幼儿照护", "2000", from, to);
        log.info("[薪资种子] 专项附加扣除标准七项已就绪");
    }

    private void seedDeduction(int type, String name, String monthly, LocalDate from, LocalDate to) {
        boolean exists = taxDeductionConfigRepository
                .findByTenantIdAndIsDeletedFalse(DEFAULT_TENANT_ID).stream()
                .anyMatch(c -> c.getDeductionType() != null && c.getDeductionType() == type);
        if (exists) {
            return;
        }
        taxDeductionConfigRepository.save(HrTaxDeductionConfig.builder()
                .deductionType(type)
                .deductionName(name)
                .monthlyAmount(new BigDecimal(monthly))
                .validFrom(from)
                .validTo(to)
                .tenantId(DEFAULT_TENANT_ID)
                .build());
    }
}
