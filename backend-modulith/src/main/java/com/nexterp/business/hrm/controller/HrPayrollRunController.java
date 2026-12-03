package com.nexterp.business.hrm.controller;

import com.nexterp.business.hrm.application.payroll.HrPayrollOrchestrationService;
import com.nexterp.engine.payroll.domain.model.HrPayrollRun;
import com.nexterp.shared.core.result.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 薪资运行控制器 (E4:运行目录状态机)
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/payroll/runs")
@RequiredArgsConstructor
public class HrPayrollRunController {

    private final HrPayrollOrchestrationService payrollOrchestrationService;
    private final com.nexterp.engine.payroll.domain.repository.HrPayrollRunRepository runRepository;

    /**
     * 运行历史列表
     */
    @GetMapping
    @PreAuthorize("hasAuthority('hr:payroll:view')")
    public Result<java.util.List<HrPayrollRun>> listRuns(@RequestParam Long tenantId) {
        return Result.success(runRepository.findByTenantIdAndIsDeletedFalseOrderByStartedAtDesc(tenantId));
    }

    /**
     * 创建薪资运行 (status=RELEASED)
     */
    @PostMapping
    @PreAuthorize("hasAuthority('hr:payroll:run')")
    public Result<String> createRun(@RequestParam Long tenantId,
                                    @RequestParam Integer year,
                                    @RequestParam Integer month,
                                    @RequestParam(required = false, defaultValue = "1000") String companyCode) {
        String runNo = payrollOrchestrationService.createRun(tenantId, year, month, companyCode);
        return Result.success(runNo);
    }

    /**
     * 试算 (逐员工引擎计算)
     */
    @PostMapping("/{runNo}/simulate")
    @PreAuthorize("hasAuthority('hr:payroll:run')")
    public Result<HrPayrollRun> simulate(@PathVariable String runNo,
                                         @RequestParam Long tenantId) {
        return Result.success(payrollOrchestrationService.simulate(tenantId, runNo));
    }

    /**
     * 确认 (批量审批+发批次聚合事件)
     */
    @PostMapping("/{runNo}/confirm")
    @PreAuthorize("hasAuthority('hr:payroll:approve')")
    public Result<HrPayrollRun> confirm(@PathVariable String runNo,
                                         @RequestParam Long tenantId,
                                         @RequestParam String confirmedBy) {
        return Result.success(payrollOrchestrationService.confirm(tenantId, runNo, confirmedBy));
    }

    /**
     * 修正 (前次置 CORRECTION,新运行重跑)
     */
    @PostMapping("/{runNo}/correct")
    @PreAuthorize("hasAuthority('hr:payroll:run')")
    public Result<String> correct(@PathVariable String runNo,
                                  @RequestParam Long tenantId) {
        return Result.success(payrollOrchestrationService.correct(tenantId, runNo));
    }

    /**
     * 查询运行
     */
    @GetMapping("/{runNo}")
    @PreAuthorize("hasAuthority('hr:payroll:view')")
    public Result<HrPayrollRun> getRun(@PathVariable String runNo) {
        return Result.success(payrollOrchestrationService.getRun(runNo));
    }
}
