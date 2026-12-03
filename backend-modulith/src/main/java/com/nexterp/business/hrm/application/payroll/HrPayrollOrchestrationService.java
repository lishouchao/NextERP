package com.nexterp.business.hrm.application.payroll;

import com.nexterp.business.hrm.HrPayrollFacade;
import com.nexterp.business.hrm.domain.model.HrAttendanceSummary;
import com.nexterp.business.hrm.domain.model.HrIt0008BasicPay;
import com.nexterp.business.hrm.domain.model.HrPayrollItem;
import com.nexterp.business.hrm.domain.model.HrPayrollResult;
import com.nexterp.business.hrm.domain.model.HrSocialInsuranceConfig;
import com.nexterp.business.hrm.domain.model.HrWageType;
import com.nexterp.business.hrm.domain.model.HrmEmployee;
import com.nexterp.business.hrm.application.service.HrPayrollItemService;
import com.nexterp.business.hrm.application.service.HrPayrollResultService;
import com.nexterp.business.hrm.event.PayrollRunCompletedEvent;
import com.nexterp.engine.payroll.application.service.HrPayrollEngineService;
import com.nexterp.engine.payroll.domain.model.HrPayrollRun;
import com.nexterp.engine.payroll.domain.model.HrTaxBracket;
import com.nexterp.engine.payroll.domain.repository.HrPayrollRunRepository;
import com.nexterp.engine.payroll.domain.repository.HrTaxBracketRepository;
import com.nexterp.engine.payroll.dto.EmployeeCalcInput;
import com.nexterp.engine.payroll.dto.EmployeeCalcOutput;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 薪资编排服务 —— 运行目录状态机(RELEASED→SIMULATED→CONFIRMED→CORRECTION)
 * 对标 SAP HRPY_RGDIR;引擎纯计算,本层装配输入+落结果
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HrPayrollOrchestrationService {

    private final HrPayrollRunRepository runRepository;
    private final HrTaxBracketRepository taxBracketRepository;
    private final HrPayrollEngineService payrollEngineService;
    private final HrPayrollFacade payrollFacade;
    private final HrPayrollResultService payrollResultService;
    private final HrPayrollItemService payrollItemService;
    private final ApplicationEventPublisher eventPublisher;

    /**
     * 创建运行 (status=RELEASED)
     */
    @Transactional(rollbackFor = Exception.class)
    public String createRun(Long tenantId, Integer year, Integer month, String companyCode) {
        String runNo = "PR" + LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String period = String.format("%04d%02d", year, month);

        HrPayrollRun run = HrPayrollRun.builder()
                .runNo(runNo)
                .batchNo(runNo)
                .payrollYear(year)
                .payrollMonth(month)
                .payrollPeriod(period)
                .companyCode(companyCode)
                .status("1")
                .startedAt(LocalDateTime.now())
                .tenantId(tenantId)
                .build();
        runRepository.save(run);
        log.info("[薪资] 运行创建: runNo={}, period={}", runNo, period);
        return runNo;
    }

    /**
     * 试算:守卫 RELEASED → 逐员工引擎计算 → 落结果 → SIMULATED
     */
    @Transactional(rollbackFor = Exception.class)
    public HrPayrollRun simulate(Long tenantId, String runNo) {
        HrPayrollRun run = getRun(runNo);
        guard(run, "1", "仅释放状态允许试算");

        List<HrmEmployee> employees = payrollFacade.listActiveEmployees(tenantId);
        if (employees.isEmpty()) {
            throw new BusinessException("无在职员工");
        }
        List<HrWageType> wageTypes = payrollFacade.listEnabledWageTypes(tenantId);
        if (wageTypes.isEmpty()) {
            throw new BusinessException("无启用工资类型");
        }
        List<EmployeeCalcInput.TaxBracketLine> brackets = loadBrackets(tenantId, run.getPayrollYear());

        BigDecimal totalGross = BigDecimal.ZERO;
        BigDecimal totalDeduction = BigDecimal.ZERO;
        BigDecimal totalTax = BigDecimal.ZERO;
        BigDecimal totalNet = BigDecimal.ZERO;

        for (HrmEmployee employee : employees) {
            EmployeeCalcInput input = buildInput(tenantId, employee, run, wageTypes, brackets);
            EmployeeCalcOutput output = payrollEngineService.calculate(input);
            persistResult(tenantId, run, employee, output, wageTypes);

            totalGross = totalGross.add(output.getGrossPay());
            totalDeduction = totalDeduction.add(output.getTotalDeduction());
            totalTax = totalTax.add(output.getIncomeTax());
            totalNet = totalNet.add(output.getNetPay());
        }

        run.setStatus("2");
        run.setEmployeeCount(employees.size());
        run.setTotalGross(totalGross);
        run.setTotalDeduction(totalDeduction);
        run.setTotalTax(totalTax);
        run.setTotalNet(totalNet);
        runRepository.save(run);
        log.info("[薪资] 试算完成: runNo={}, 员工={}, 应发={}, 实发={}",
                runNo, employees.size(), totalGross, totalNet);
        return run;
    }

    /**
     * 确认:守卫 SIMULATED → 批量审批 → CONFIRMED → 发事件(仅聚合)
     */
    @Transactional(rollbackFor = Exception.class)
    public HrPayrollRun confirm(Long tenantId, String runNo, String confirmedBy) {
        HrPayrollRun run = getRun(runNo);
        guard(run, "2", "仅试算状态允许确认");

        payrollResultService.batchApprove(run.getPayrollPeriod(), tenantId, confirmedBy);

        run.setStatus("3");
        run.setConfirmedBy(confirmedBy);
        run.setFinishedAt(LocalDateTime.now());
        runRepository.save(run);

        eventPublisher.publishEvent(new PayrollRunCompletedEvent(
                run.getRunNo(), run.getBatchNo(), run.getPayrollPeriod(), run.getCompanyCode(),
                run.getEmployeeCount(), run.getTotalGross(), run.getTotalDeduction(),
                run.getTotalTax(), run.getTotalNet(), run.getStatus(), tenantId));
        log.info("[薪资] 确认完成: runNo={}, 实发合计={}", runNo, run.getTotalNet());
        return run;
    }

    /**
     * 修正:守卫 CONFIRMED → 前次置 CORRECTION → 新运行从试算重跑
     */
    @Transactional(rollbackFor = Exception.class)
    public String correct(Long tenantId, String runNo) {
        HrPayrollRun run = getRun(runNo);
        guard(run, "3", "仅确认状态允许修正");

        run.setStatus("4");
        runRepository.save(run);

        String newRunNo = createRun(tenantId, run.getPayrollYear(), run.getPayrollMonth(), run.getCompanyCode());
        log.info("[薪资] 修正运行: {} → {}", runNo, newRunNo);
        return newRunNo;
    }

    public HrPayrollRun getRun(String runNo) {
        return runRepository.findByRunNoAndIsDeletedFalse(runNo)
                .orElseThrow(() -> new BusinessException("薪资运行不存在: " + runNo));
    }

    // ── 内部 ──

    private void guard(HrPayrollRun run, String expectedStatus, String message) {
        if (!expectedStatus.equals(run.getStatus())) {
            throw new BusinessException(message + ",当前状态: " + run.getStatus());
        }
    }

    private List<EmployeeCalcInput.TaxBracketLine> loadBrackets(Long tenantId, Integer year) {
        List<HrTaxBracket> brackets = taxBracketRepository
                .findByTaxYearAndTenantIdAndIsDeletedFalseOrderByBracketLevelAsc(year, tenantId);
        if (brackets.isEmpty()) {
            brackets = taxBracketRepository
                    .findByTaxYearAndTenantIdAndIsDeletedFalseOrderByBracketLevelAsc(2026, tenantId);
        }
        return brackets.stream()
                .map(b -> EmployeeCalcInput.TaxBracketLine.builder()
                        .bracketLevel(b.getBracketLevel())
                        .lowerBound(b.getLowerBound())
                        .upperBound(b.getUpperBound())
                        .rate(b.getRate())
                        .quickDeduction(b.getQuickDeduction())
                        .build())
                .toList();
    }

    /**
     * 装配单员工计算输入 (经 Facade 取 HR 主数据)
     */
    private EmployeeCalcInput buildInput(Long tenantId, HrmEmployee employee, HrPayrollRun run,
                                         List<HrWageType> wageTypes,
                                         List<EmployeeCalcInput.TaxBracketLine> brackets) {
        // IT0008 工资项
        Map<String, BigDecimal> it0008Items = new HashMap<>();
        Optional<HrIt0008BasicPay> pay = payrollFacade.getCurrentPay(employee.getId());
        pay.ifPresent(p -> {
            it0008Items.put("basicSalary", p.getBasicSalary());
            it0008Items.put("positionSalary", p.getPositionSalary());
            it0008Items.put("performanceTotal", p.getPerformanceBase() != null && p.getPerformanceRatio() != null
                    ? p.getPerformanceBase().multiply(p.getPerformanceRatio())
                            .divide(new BigDecimal("100"), 2, java.math.RoundingMode.HALF_UP)
                    : BigDecimal.ZERO);
            it0008Items.put("seniorityPay", p.getSeniorityPay());
            it0008Items.put("monthlyTotal", p.calculateMonthlyTotal());
        });

        // 考勤统计
        EmployeeCalcInput.AttendanceSummarySnapshot attendance = payrollFacade
                .getAttendanceSummary(employee.getId(), run.getPayrollYear(), run.getPayrollMonth(), tenantId)
                .map(this::toAttendanceSnapshot)
                .orElse(null);

        // 社保公积金:员工级优先,城市配置兜底
        BigDecimal employeeSocial = payrollFacade.getEmployeeSocialPersonal(employee.getId());
        BigDecimal employeeFund = payrollFacade.getEmployeeFundPersonal(employee.getId());
        EmployeeCalcInput.InsuranceConfigSnapshot insuranceConfig = null;
        if (employeeSocial == null || employeeFund == null) {
            Optional<HrSocialInsuranceConfig> cfg = payrollFacade.getInsuranceConfig(tenantId, null);
            if (cfg.isPresent()) {
                HrSocialInsuranceConfig c = cfg.get();
                insuranceConfig = EmployeeCalcInput.InsuranceConfigSnapshot.builder()
                        .socialBaseMin(c.getBaseMin())
                        .socialBaseMax(c.getBaseMax())
                        .fundBaseMin(c.getBaseMin())
                        .fundBaseMax(c.getBaseMax())
                        .socialPersonalRate(c.getTotalPersonalRate())
                        .fundPersonalRate(null)
                        .socialBase(pay.map(p -> p.calculateMonthlyTotal()).orElse(BigDecimal.ZERO))
                        .fundBase(pay.map(p -> p.calculateMonthlyTotal()).orElse(BigDecimal.ZERO))
                        .build();
            }
        }

        List<EmployeeCalcInput.WageTypeLine> wageTypeLines = wageTypes.stream()
                .map(w -> EmployeeCalcInput.WageTypeLine.builder()
                        .wageTypeCode(w.getWageTypeCode())
                        .wageTypeName(w.getWageTypeName())
                        .wageCategory(w.getWageCategory())
                        .calcType(w.getCalcType())
                        .fixedAmount(w.getFixedAmount())
                        .ratio(w.getRatio())
                        .baseMin(w.getBaseMin())
                        .baseMax(w.getBaseMax())
                        .isTaxable(w.getIsTaxable())
                        .isSocialBase(w.getIsSocialBase())
                        .isFundBase(w.getIsFundBase())
                        .dcIndicator(w.getDcIndicator())
                        .sortOrder(w.getSortOrder())
                        .valuationBase(w.getValuationBase())
                        .baseWageTypeCode(w.getBaseWageTypeCode())
                        .operator(w.getOperator())
                        .build())
                .toList();

        return EmployeeCalcInput.builder()
                .tenantId(tenantId)
                .employeeId(employee.getId())
                .employeeNo(employee.getEmployeeNo())
                .employeeName(employee.getEmployeeName())
                .companyCode(run.getCompanyCode())
                .payrollYear(run.getPayrollYear())
                .payrollMonth(run.getPayrollMonth())
                .it0008Items(it0008Items)
                .attendance(attendance)
                .employeeSocialPersonal(employeeSocial)
                .employeeFundPersonal(employeeFund)
                .insuranceConfig(insuranceConfig)
                .wageTypes(wageTypeLines)
                .taxBrackets(brackets)
                .build();
    }

    private EmployeeCalcInput.AttendanceSummarySnapshot toAttendanceSnapshot(HrAttendanceSummary att) {
        return EmployeeCalcInput.AttendanceSummarySnapshot.builder()
                .workDays(att.getWorkDays())
                .absenceDays(att.getAbsenceDays())
                .overtimeHoursNormal(att.getOvertimeHoursNormal())
                .overtimeHoursWeekend(att.getOvertimeHoursWeekend())
                .overtimeHoursHoliday(att.getOvertimeHoursHoliday())
                .taxDeductionMonthly(att.getTaxDeductionMonthly())
                .build();
    }

    /**
     * 落员工结果 (HrPayrollResult + 逐工资类型 HrPayrollItem 行)
     */
    private void persistResult(Long tenantId, HrPayrollRun run, HrmEmployee employee,
                               EmployeeCalcOutput output, List<HrWageType> wageTypes) {
        HrPayrollResult result = HrPayrollResult.builder()
                .batchNo(run.getBatchNo())
                .employeeId(employee.getId())
                .employeeNo(employee.getEmployeeNo())
                .employeeName(employee.getEmployeeName())
                .payrollYear(run.getPayrollYear())
                .payrollMonth(run.getPayrollMonth())
                .payrollPeriod(run.getPayrollPeriod())
                .companyCode(run.getCompanyCode())
                .grossPay(output.getGrossPay())
                .totalDeduction(output.getTotalDeduction())
                .socialPersonal(output.getSocialPersonal())
                .fundPersonal(output.getFundPersonal())
                .incomeTax(output.getIncomeTax())
                .payrollStatus("1")
                .calculatedBy("PAYROLL-ENGINE")
                .tenantId(tenantId)
                .build();
        Long resultId = payrollResultService.create(result);

        List<HrPayrollItem> items = output.getLines().stream()
                .map(l -> (HrPayrollItem) HrPayrollItem.builder()
                        .payrollResultId(resultId)
                        .employeeId(employee.getId())
                        .employeeNo(employee.getEmployeeNo())
                        .payrollPeriod(run.getPayrollPeriod())
                        .wageTypeId(resolveWageTypeId(wageTypes, l.getWageTypeCode()))
                        .wageTypeCode(l.getWageTypeCode())
                        .wageTypeName(l.getWageTypeName())
                        .wageCategory(l.getWageCategory())
                        .sortOrder(l.getSortOrder())
                        .dcIndicator(l.getDcIndicator())
                        .calcBase(l.getCalcBase())
                        .calcRatio(l.getCalcRatio())
                        .amount(l.getAmount())
                        .tenantId(tenantId)
                        .build())
                .toList();
        payrollItemService.batchCreate(items);
    }

    private Long resolveWageTypeId(List<HrWageType> wageTypes, String code) {
        return wageTypes.stream()
                .filter(w -> code.equals(w.getWageTypeCode()))
                .map(HrWageType::getId)
                .findFirst().orElse(null);
    }
}
