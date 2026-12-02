package com.nexterp.engine.payroll.application.service;

import com.nexterp.engine.payroll.dto.EmployeeCalcInput;
import com.nexterp.engine.payroll.dto.EmployeeCalcOutput;
import com.nexterp.shared.core.exception.BusinessException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 薪资引擎测试 (E4:估值链/四 calcType/社保夹取/个税算例)
 *
 * @author NextERP
 */
class HrPayrollEngineServiceTest {

    private final HrPayrollEngineService engineService = new HrPayrollEngineService();

    private List<EmployeeCalcInput.TaxBracketLine> brackets2026() {
        return List.of(
                bracket(1, "0", "36000", "3", "0"),
                bracket(2, "36000", "144000", "10", "2520"),
                bracket(3, "144000", "300000", "20", "16920"),
                bracket(4, "300000", "420000", "25", "31920"),
                bracket(5, "420000", "660000", "30", "52920"),
                bracket(6, "660000", "960000", "35", "85920"),
                bracket(7, "960000", null, "45", "181920"));
    }

    private EmployeeCalcInput.TaxBracketLine bracket(int level, String lower, String upper,
                                                     String rate, String quick) {
        return EmployeeCalcInput.TaxBracketLine.builder()
                .bracketLevel(level)
                .lowerBound(new BigDecimal(lower))
                .upperBound(upper != null ? new BigDecimal(upper) : null)
                .rate(new BigDecimal(rate))
                .quickDeduction(new BigDecimal(quick))
                .build();
    }

    private EmployeeCalcInput.WageTypeLine wageType(String code, String name, String category,
                                                    String calcType, String dc, int sortOrder,
                                                    Boolean taxable) {
        return EmployeeCalcInput.WageTypeLine.builder()
                .wageTypeCode(code)
                .wageTypeName(name)
                .wageCategory(category)
                .calcType(calcType)
                .dcIndicator(dc)
                .sortOrder(sortOrder)
                .isTaxable(taxable)
                .isSocialBase(false)
                .isFundBase(false)
                .build();
    }

    @Test
    @DisplayName("个税算例 - 月薪 20000/社保 2000/公积金 2400/专项 3000 → 月税 550")
    void testIncomeTax_CalcCase() {
        // 应税工资 20000(社保/公积金/个税行外的 D 行),社保 2000/公积金 2400 为员工级金额
        EmployeeCalcInput input = EmployeeCalcInput.builder()
                .tenantId(1L)
                .employeeId(1L)
                .employeeNo("E0001")
                .it0008Items(Map.of("basicSalary", new BigDecimal("20000")))
                .employeeSocialPersonal(new BigDecimal("2000"))
                .employeeFundPersonal(new BigDecimal("2400"))
                .attendance(EmployeeCalcInput.AttendanceSummarySnapshot.builder()
                        .taxDeductionMonthly(new BigDecimal("3000")).build())
                .wageTypes(List.of(
                        wageType("1001", "基本工资", "1", "1", "D", 10, true)
                                .toBuilder().valuationBase(2).baseWageTypeCode("basicSalary").build()))
                .taxBrackets(brackets2026())
                .build();

        EmployeeCalcOutput output = engineService.calculate(input);

        // 应发 20000
        assertEquals(0, output.getGrossPay().compareTo(new BigDecimal("20000")));
        // 月应税 = 20000 − 2000 − 2400 − 5000 − 3000 = 7600
        // 年应税 = 91200 → 10% 档 → 年税 91200×10%−2520 = 6600 → 月税 550
        assertEquals(0, output.getIncomeTax().compareTo(new BigDecimal("550")));
        // 实发 = 20000 − 2000 − 2400 − 550 = 15050
        assertEquals(0, output.getNetPay().compareTo(new BigDecimal("15050")));
    }

    @Test
    @DisplayName("估值链拓扑 - 比例引用前序工资类型(乱序输入)")
    void testValuationChain_TopologicalOrder() {
        // BONUS 20% × 依赖 BASIC(valuationBase=6),乱序传入(bonus 在前)
        EmployeeCalcInput.WageTypeLine bonus = wageType("1003", "绩效工资", "1", "2", "D", 30, true)
                .toBuilder().ratio(new BigDecimal("20")).valuationBase(6)
                .baseWageTypeCode("1001").build();
        // BASIC:固定金额类,估值基准=IT0008 basicSalary=10000
        EmployeeCalcInput.WageTypeLine basic = wageType("1001", "基本工资", "1", "1", "D", 10, true)
                .toBuilder().valuationBase(2).baseWageTypeCode("basicSalary").build();

        EmployeeCalcInput input = EmployeeCalcInput.builder()
                .tenantId(1L)
                .it0008Items(Map.of("basicSalary", new BigDecimal("10000")))
                .employeeSocialPersonal(BigDecimal.ZERO)
                .employeeFundPersonal(BigDecimal.ZERO)
                .attendance(EmployeeCalcInput.AttendanceSummarySnapshot.builder()
                        .taxDeductionMonthly(BigDecimal.ZERO).build())
                .wageTypes(List.of(bonus, basic))
                .taxBrackets(brackets2026())
                .build();

        EmployeeCalcOutput output = engineService.calculate(input);

        // 基本 10000 + 绩效 10000×20% = 12000
        assertEquals(0, output.getGrossPay().compareTo(new BigDecimal("12000")));
        assertEquals(2, output.getLines().size());
        // 绩效行的基准=10000(前序值)
        EmployeeCalcOutput.ValuationLine bonusLine = output.getLines().stream()
                .filter(l -> "1003".equals(l.getWageTypeCode())).findFirst().orElseThrow();
        assertEquals(0, bonusLine.getCalcBase().compareTo(new BigDecimal("10000")));
        assertEquals(0, bonusLine.getAmount().compareTo(new BigDecimal("2000")));
    }

    @Test
    @DisplayName("估值链环检测 - 抛异常")
    void testValuationChain_CycleDetection() {
        EmployeeCalcInput.WageTypeLine a = wageType("A", "A", "1", "2", "D", 10, true)
                .toBuilder().valuationBase(6).baseWageTypeCode("B").build();
        EmployeeCalcInput.WageTypeLine b = wageType("B", "B", "1", "2", "D", 20, true)
                .toBuilder().valuationBase(6).baseWageTypeCode("A").build();

        assertThrows(BusinessException.class, () ->
                engineService.topologicalSort(List.of(a, b)));
    }

    @Test
    @DisplayName("社保 - 无员工级金额时按城市费率×基数(夹上限)")
    void testSocial_ClampToMax() {
        EmployeeCalcInput input = EmployeeCalcInput.builder()
                .tenantId(1L)
                .it0008Items(Map.of("basicSalary", new BigDecimal("50000")))
                .employeeSocialPersonal(null)  // 无员工级
                .employeeFundPersonal(BigDecimal.ZERO)
                .attendance(EmployeeCalcInput.AttendanceSummarySnapshot.builder()
                        .taxDeductionMonthly(BigDecimal.ZERO).build())
                .wageTypes(List.of(wageType("1001", "基本工资", "1", "1", "D", 10, true)
                        .toBuilder().valuationBase(2).baseWageTypeCode("basicSalary").build()))
                .insuranceConfig(EmployeeCalcInput.InsuranceConfigSnapshot.builder()
                        .socialBase(new BigDecimal("50000"))   // 超上限
                        .socialBaseMin(new BigDecimal("3000"))
                        .socialBaseMax(new BigDecimal("30000"))
                        .socialPersonalRate(new BigDecimal("10.5"))
                        .build())
                .taxBrackets(brackets2026())
                .build();

        EmployeeCalcOutput output = engineService.calculate(input);

        // 基数夹到 30000,社保 = 30000×10.5% = 3150
        assertEquals(0, output.getSocialPersonal().compareTo(new BigDecimal("3150")));
    }

    @Test
    @DisplayName("结构化估值 - MULTIPLY_RATIO 运算符")
    void testStructuredValuation_MultiplyRatio() {
        EmployeeCalcInput.WageTypeLine seniority = wageType("1004", "工龄工资", "2", "3", "D", 40, true)
                .toBuilder().valuationBase(2).baseWageTypeCode("seniorityPay")
                .operator("MULTIPLY_RATIO").ratio(new BigDecimal("50")).build();

        EmployeeCalcInput input = EmployeeCalcInput.builder()
                .tenantId(1L)
                .it0008Items(Map.of("seniorityPay", new BigDecimal("1000")))
                .employeeSocialPersonal(BigDecimal.ZERO)
                .employeeFundPersonal(BigDecimal.ZERO)
                .attendance(EmployeeCalcInput.AttendanceSummarySnapshot.builder()
                        .taxDeductionMonthly(BigDecimal.ZERO).build())
                .wageTypes(List.of(seniority))
                .taxBrackets(brackets2026())
                .build();

        EmployeeCalcOutput output = engineService.calculate(input);

        // 1000 × 50% = 500
        assertEquals(0, output.getLines().get(0).getAmount().compareTo(new BigDecimal("500")));
    }

    @Test
    @DisplayName("起征点下 - 个税为零")
    void testIncomeTax_BelowThreshold() {
        EmployeeCalcInput input = EmployeeCalcInput.builder()
                .tenantId(1L)
                .it0008Items(Map.of("basicSalary", new BigDecimal("4000")))
                .employeeSocialPersonal(BigDecimal.ZERO)
                .employeeFundPersonal(BigDecimal.ZERO)
                .attendance(EmployeeCalcInput.AttendanceSummarySnapshot.builder()
                        .taxDeductionMonthly(BigDecimal.ZERO).build())
                .wageTypes(List.of(wageType("1001", "基本工资", "1", "1", "D", 10, true)
                        .toBuilder().valuationBase(2).baseWageTypeCode("basicSalary").build()))
                .taxBrackets(brackets2026())
                .build();

        EmployeeCalcOutput output = engineService.calculate(input);

        assertEquals(0, output.getIncomeTax().compareTo(BigDecimal.ZERO));
        assertEquals(0, output.getNetPay().compareTo(new BigDecimal("4000")));
    }
}
