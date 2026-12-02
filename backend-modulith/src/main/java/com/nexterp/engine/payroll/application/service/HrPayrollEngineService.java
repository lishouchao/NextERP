package com.nexterp.engine.payroll.application.service;

import com.nexterp.engine.payroll.dto.EmployeeCalcInput;
import com.nexterp.engine.payroll.dto.EmployeeCalcOutput;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 薪资计算引擎执行器 —— 结构化估值特征(不用表达式 DSL)
 * 四步:估值链拓扑排序 → 逐工资类型计算 → 社保公积金(员工级优先/城市配置夹取)→ 个税(年表×月度换算)
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HrPayrollEngineService {

    /** 个税起征点(月) */
    private static final BigDecimal TAX_THRESHOLD = new BigDecimal("5000");

    @lombok.Builder
    @lombok.Data
    public static class CalcContext {
        Map<String, BigDecimal> computed = new HashMap<>();
    }

    /**
     * 单员工薪资计算(纯函数,无 JPA)
     */
    public EmployeeCalcOutput calculate(EmployeeCalcInput input) {
        List<EmployeeCalcInput.WageTypeLine> ordered = topologicalSort(input.getWageTypes());

        List<EmployeeCalcOutput.ValuationLine> lines = new ArrayList<>();
        Map<String, BigDecimal> computed = new HashMap<>();
        BigDecimal grossPay = BigDecimal.ZERO;
        BigDecimal taxableGross = BigDecimal.ZERO;
        BigDecimal socialBaseSum = BigDecimal.ZERO;
        BigDecimal fundBaseSum = BigDecimal.ZERO;

        for (EmployeeCalcInput.WageTypeLine wt : ordered) {
            BigDecimal base = resolveValuationBase(wt, input, computed);
            BigDecimal amount = calculateWageType(wt, base, input);
            amount = clamp(amount, wt.getBaseMin(), wt.getBaseMax());

            computed.put(wt.getWageTypeCode(), amount);
            lines.add(EmployeeCalcOutput.ValuationLine.builder()
                    .wageTypeCode(wt.getWageTypeCode())
                    .wageTypeName(wt.getWageTypeName())
                    .wageCategory(wt.getWageCategory())
                    .dcIndicator(wt.getDcIndicator())
                    .calcBase(base)
                    .calcRatio(wt.getRatio())
                    .amount(amount)
                    .sortOrder(wt.getSortOrder())
                    .build());

            if ("D".equals(wt.getDcIndicator())) {
                grossPay = grossPay.add(amount);
                if (Boolean.TRUE.equals(wt.getIsTaxable())) {
                    taxableGross = taxableGross.add(amount);
                }
                if (Boolean.TRUE.equals(wt.getIsSocialBase())) {
                    socialBaseSum = socialBaseSum.add(amount);
                }
                if (Boolean.TRUE.equals(wt.getIsFundBase())) {
                    fundBaseSum = fundBaseSum.add(amount);
                }
            }
        }

        // ── 社保公积金 ──
        BigDecimal socialPersonal = resolveSocialPersonal(input, socialBaseSum);
        BigDecimal fundPersonal = resolveFundPersonal(input, fundBaseSum);

        // ── 个税(年表×月度换算简化;累计预扣列后续) ──
        BigDecimal taxDeductionMonthly = input.getAttendance() != null
                && input.getAttendance().getTaxDeductionMonthly() != null
                ? input.getAttendance().getTaxDeductionMonthly() : BigDecimal.ZERO;
        BigDecimal monthlyTaxable = taxableGross
                .subtract(socialPersonal)
                .subtract(fundPersonal)
                .subtract(TAX_THRESHOLD)
                .subtract(taxDeductionMonthly);
        if (monthlyTaxable.compareTo(BigDecimal.ZERO) < 0) {
            monthlyTaxable = BigDecimal.ZERO;
        }
        BigDecimal incomeTax = calculateIncomeTax(monthlyTaxable, input.getTaxBrackets());

        // 扣款合计
        BigDecimal otherDeductions = lines.stream()
                .filter(l -> "C".equals(l.getDcIndicator())
                        && "4".equals(l.getWageCategory()))
                .map(EmployeeCalcOutput.ValuationLine::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalDeduction = socialPersonal.add(fundPersonal).add(incomeTax).add(otherDeductions);
        BigDecimal netPay = grossPay.subtract(totalDeduction);
        if (netPay.compareTo(BigDecimal.ZERO) < 0) {
            netPay = BigDecimal.ZERO;
        }

        log.info("[薪资引擎] {} {}: 应发={}, 社保={}, 公积金={}, 个税={}, 实发={}",
                input.getEmployeeNo(), input.getEmployeeName(),
                grossPay, socialPersonal, fundPersonal, incomeTax, netPay);

        return EmployeeCalcOutput.builder()
                .employeeId(input.getEmployeeId())
                .employeeNo(input.getEmployeeNo())
                .employeeName(input.getEmployeeName())
                .grossPay(grossPay)
                .totalDeduction(totalDeduction)
                .socialPersonal(socialPersonal)
                .fundPersonal(fundPersonal)
                .incomeTax(incomeTax)
                .netPay(netPay)
                .lines(lines)
                .build();
    }

    /**
     * 估值链 Kahn 拓扑排序:valuationBase=6(前序工资类型)为依赖边,其余按 sortOrder
     */
    List<EmployeeCalcInput.WageTypeLine> topologicalSort(List<EmployeeCalcInput.WageTypeLine> wageTypes) {
        List<EmployeeCalcInput.WageTypeLine> remaining = new ArrayList<>(wageTypes);
        List<EmployeeCalcInput.WageTypeLine> sorted = new ArrayList<>();
        Map<String, EmployeeCalcInput.WageTypeLine> byCode = new HashMap<>();
        wageTypes.forEach(w -> byCode.put(w.getWageTypeCode(), w));

        java.util.Set<String> resolved = new java.util.HashSet<>();
        while (!remaining.isEmpty()) {
            boolean progressed = false;
            java.util.Iterator<EmployeeCalcInput.WageTypeLine> it = remaining.iterator();
            while (it.hasNext()) {
                EmployeeCalcInput.WageTypeLine wt = it.next();
                boolean depsMet = wt.getValuationBase() == null
                        || wt.getValuationBase() != 6
                        || resolved.contains(wt.getBaseWageTypeCode());
                if (depsMet) {
                    sorted.add(wt);
                    resolved.add(wt.getWageTypeCode());
                    it.remove();
                    progressed = true;
                }
            }
            if (!progressed) {
                throw new BusinessException("工资类型估值链存在环: "
                        + remaining.stream().map(EmployeeCalcInput.WageTypeLine::getWageTypeCode).toList());
            }
        }
        // 稳定序:拓扑序内同层按 sortOrder
        sorted.sort(java.util.Comparator.comparing(w -> w.getSortOrder() != null ? w.getSortOrder() : 0));
        return sorted;
    }

    /**
     * 估值基准解析 (valuationBase 1-7)
     */
    private BigDecimal resolveValuationBase(EmployeeCalcInput.WageTypeLine wt,
                                           EmployeeCalcInput input,
                                           Map<String, BigDecimal> computed) {
        if (wt.getValuationBase() == null) {
            return BigDecimal.ZERO;
        }
        return switch (wt.getValuationBase()) {
            case 1 -> BigDecimal.ONE; // 固定额语义:amount 直接取 fixedAmount
            case 2 -> input.getIt0008Items() != null
                    ? input.getIt0008Items().getOrDefault(wt.getBaseWageTypeCode(), BigDecimal.ZERO)
                    : BigDecimal.ZERO;
            case 3 -> resolveAttendanceValue(wt, input);
            case 4 -> input.getInsuranceConfig() != null && input.getInsuranceConfig().getSocialBase() != null
                    ? input.getInsuranceConfig().getSocialBase() : BigDecimal.ZERO;
            case 5 -> input.getInsuranceConfig() != null && input.getInsuranceConfig().getFundBase() != null
                    ? input.getInsuranceConfig().getFundBase() : BigDecimal.ZERO;
            case 6 -> computed.getOrDefault(wt.getBaseWageTypeCode(), BigDecimal.ZERO);
            case 7 -> BigDecimal.ZERO; // 应税剩余由个税步骤单独处理
            default -> BigDecimal.ZERO;
        };
    }

    private BigDecimal resolveAttendanceValue(EmployeeCalcInput.WageTypeLine wt, EmployeeCalcInput input) {
        if (input.getAttendance() == null) {
            return BigDecimal.ZERO;
        }
        EmployeeCalcInput.AttendanceSummarySnapshot att = input.getAttendance();
        return switch (wt.getBaseWageTypeCode()) {
            case "workDays" -> nvl(att.getWorkDays());
            case "absenceDays" -> nvl(att.getAbsenceDays());
            case "overtimeHoursNormal" -> nvl(att.getOvertimeHoursNormal());
            case "overtimeHoursWeekend" -> nvl(att.getOvertimeHoursWeekend());
            case "overtimeHoursHoliday" -> nvl(att.getOvertimeHoursHoliday());
            default -> BigDecimal.ZERO;
        };
    }

    /**
     * 四种 calcType 计算(与 valuationBase 正交:基准先行,calcType 决定从基准得出金额的方式)
     * - calcType=1 固定金额:取 fixedAmount
     * - calcType=2 按比例:基准 × ratio%
     * - calcType=3 结构化估值:operator 作用于基准
     * - calcType=4 累进税率:以基准为应税所得(含起征点扣减)
     */
    private BigDecimal calculateWageType(EmployeeCalcInput.WageTypeLine wt, BigDecimal base,
                                         EmployeeCalcInput input) {
        String calcType = wt.getCalcType() != null ? wt.getCalcType() : "1";
        return switch (calcType) {
            // 固定金额:有估值基准(IT0008/统计/前序)时取基准,否则取固定额
            case "1" -> wt.getValuationBase() != null && wt.getValuationBase() > 1
                    ? base : nvl(wt.getFixedAmount());
            case "2" -> base.multiply(nvl(wt.getRatio()))
                    .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP); // 比例
            case "3" -> applyOperator(wt, base); // 结构化估值特征
            case "4" -> calculateIncomeTax(
                    base.subtract(TAX_THRESHOLD).max(BigDecimal.ZERO), input.getTaxBrackets()); // 累进税率(calcType=4 直接以 base 为税基)
            default -> BigDecimal.ZERO;
        };
    }

    private BigDecimal applyOperator(EmployeeCalcInput.WageTypeLine wt, BigDecimal base) {
        String op = wt.getOperator() != null ? wt.getOperator() : "ADD";
        return switch (op) {
            case "SUBTRACT" -> base.negate();
            case "MULTIPLY_RATIO" -> base.multiply(nvl(wt.getRatio()))
                    .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
            default -> base; // ADD
        };
    }

    /**
     * 社保个人:员工级 0591 金额优先;无则城市费率×基数(夹 Min/Max)
     */
    private BigDecimal resolveSocialPersonal(EmployeeCalcInput input, BigDecimal socialBaseSum) {
        if (input.getEmployeeSocialPersonal() != null) {
            return input.getEmployeeSocialPersonal();
        }
        EmployeeCalcInput.InsuranceConfigSnapshot cfg = input.getInsuranceConfig();
        if (cfg == null || cfg.getSocialPersonalRate() == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal base = clamp(nvl(cfg.getSocialBase()), cfg.getSocialBaseMin(), cfg.getSocialBaseMax());
        return base.multiply(cfg.getSocialPersonalRate())
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    private BigDecimal resolveFundPersonal(EmployeeCalcInput input, BigDecimal fundBaseSum) {
        if (input.getEmployeeFundPersonal() != null) {
            return input.getEmployeeFundPersonal();
        }
        EmployeeCalcInput.InsuranceConfigSnapshot cfg = input.getInsuranceConfig();
        if (cfg == null || cfg.getFundPersonalRate() == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal base = clamp(nvl(cfg.getFundBase()), cfg.getFundBaseMin(), cfg.getFundBaseMax());
        return base.multiply(cfg.getFundPersonalRate())
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    /**
     * 个税:月应税×12 查年度档;月税=(年税基×rate−速算扣除)/12
     */
    private BigDecimal calculateIncomeTax(BigDecimal monthlyTaxable,
                                         List<EmployeeCalcInput.TaxBracketLine> brackets) {
        if (monthlyTaxable.compareTo(BigDecimal.ZERO) <= 0 || brackets == null || brackets.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal annualTaxable = monthlyTaxable.multiply(BigDecimal.valueOf(12));

        EmployeeCalcInput.TaxBracketLine matched = brackets.stream()
                .filter(b -> annualTaxable.compareTo(b.getLowerBound()) >= 0
                        && (b.getUpperBound() == null || annualTaxable.compareTo(b.getUpperBound()) < 0))
                .findFirst()
                .orElse(brackets.get(brackets.size() - 1));

        BigDecimal annualTax = annualTaxable.multiply(matched.getRate())
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP)
                .subtract(matched.getQuickDeduction());
        if (annualTax.compareTo(BigDecimal.ZERO) < 0) {
            annualTax = BigDecimal.ZERO;
        }
        return annualTax.divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);
    }

    private BigDecimal clamp(BigDecimal value, BigDecimal min, BigDecimal max) {
        BigDecimal v = value != null ? value : BigDecimal.ZERO;
        if (min != null && v.compareTo(min) < 0) {
            v = min;
        }
        if (max != null && v.compareTo(max) > 0) {
            v = max;
        }
        return v;
    }

    private BigDecimal nvl(BigDecimal value) {
        return value != null ? value : BigDecimal.ZERO;
    }
}
