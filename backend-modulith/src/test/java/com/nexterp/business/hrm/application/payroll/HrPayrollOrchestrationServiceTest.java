package com.nexterp.business.hrm.application.payroll;

import com.nexterp.business.hrm.HrPayrollFacade;
import com.nexterp.business.hrm.application.service.HrPayrollItemService;
import com.nexterp.business.hrm.application.service.HrPayrollResultService;
import com.nexterp.business.hrm.domain.model.HrmEmployee;
import com.nexterp.business.hrm.event.PayrollRunCompletedEvent;
import com.nexterp.engine.payroll.application.service.HrPayrollEngineService;
import com.nexterp.engine.payroll.domain.model.HrPayrollRun;
import com.nexterp.engine.payroll.domain.repository.HrPayrollRunRepository;
import com.nexterp.engine.payroll.domain.repository.HrTaxBracketRepository;
import com.nexterp.shared.core.exception.BusinessException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * 薪资编排测试 (E4:状态机守卫+批次聚合+事件脱敏)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class HrPayrollOrchestrationServiceTest {

    @Mock
    private HrPayrollRunRepository runRepository;

    @Mock
    private HrTaxBracketRepository taxBracketRepository;

    @Mock
    private HrPayrollEngineService payrollEngineService;

    @Mock
    private HrPayrollFacade payrollFacade;

    @Mock
    private HrPayrollResultService payrollResultService;

    @Mock
    private HrPayrollItemService payrollItemService;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private HrPayrollOrchestrationService orchestrationService;

    private HrPayrollRun run(String runNo, String status) {
        HrPayrollRun run = HrPayrollRun.builder()
                .runNo(runNo)
                .batchNo(runNo)
                .payrollYear(2026)
                .payrollMonth(11)
                .payrollPeriod("202611")
                .companyCode("1000")
                .status(status)
                .tenantId(1L)
                .build();
        run.setId(1L);
        return run;
    }

    @Test
    @DisplayName("状态机守卫 - 未释放不能试算")
    void testGuard_SimulateRequiresReleased() {
        when(runRepository.findByRunNoAndIsDeletedFalse("PR1")).thenReturn(Optional.of(run("PR1", "3")));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> orchestrationService.simulate(1L, "PR1"));
        assertTrue(ex.getMessage().contains("仅释放状态允许试算"));
    }

    @Test
    @DisplayName("状态机守卫 - 未试算不能确认")
    void testGuard_ConfirmRequiresSimulated() {
        when(runRepository.findByRunNoAndIsDeletedFalse("PR1")).thenReturn(Optional.of(run("PR1", "1")));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> orchestrationService.confirm(1L, "PR1", "admin"));
        assertTrue(ex.getMessage().contains("仅试算状态允许确认"));
    }

    @Test
    @DisplayName("状态机守卫 - 未确认不能修正")
    void testGuard_CorrectRequiresConfirmed() {
        when(runRepository.findByRunNoAndIsDeletedFalse("PR1")).thenReturn(Optional.of(run("PR1", "2")));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> orchestrationService.correct(1L, "PR1"));
        assertTrue(ex.getMessage().contains("仅确认状态允许修正"));
    }

    @Test
    @DisplayName("试算 - 逐员工计算+聚合统计+状态置 SIMULATED")
    void testSimulate_Aggregates() {
        HrPayrollRun run = run("PR1", "1");
        when(runRepository.findByRunNoAndIsDeletedFalse("PR1")).thenReturn(Optional.of(run));

        HrmEmployee employee = HrmEmployee.builder()
                .employeeNo("E0001").employeeName("张三").build();
        employee.setId(100L);
        when(payrollFacade.listActiveEmployees(1L)).thenReturn(List.of(employee));
        when(payrollFacade.listEnabledWageTypes(1L)).thenReturn(List.of(
                com.nexterp.business.hrm.domain.model.HrWageType.builder()
                        .wageTypeCode("1001").wageTypeName("基本工资")
                        .wageCategory("1").calcType("1")
                        .valuationBase(2).baseWageTypeCode("basicSalary")
                        .dcIndicator("D").sortOrder(10)
                        .isTaxable(true).isSocialBase(false).isFundBase(false)
                        .build()));
        when(payrollFacade.getCurrentPay(100L)).thenReturn(Optional.empty());
        when(payrollFacade.getEmployeeSocialPersonal(100L)).thenReturn(new BigDecimal("2000"));
        when(payrollFacade.getEmployeeFundPersonal(100L)).thenReturn(new BigDecimal("2400"));
        when(payrollFacade.getAttendanceSummary(eq(100L), eq(2026), eq(11), eq(1L)))
                .thenReturn(Optional.empty());
        when(taxBracketRepository.findByTaxYearAndTenantIdAndIsDeletedFalseOrderByBracketLevelAsc(2026, 1L))
                .thenReturn(List.of());

        when(payrollEngineService.calculate(any())).thenReturn(
                com.nexterp.engine.payroll.dto.EmployeeCalcOutput.builder()
                        .employeeId(100L).employeeNo("E0001")
                        .grossPay(new BigDecimal("20000"))
                        .totalDeduction(new BigDecimal("4950"))
                        .incomeTax(new BigDecimal("550"))
                        .netPay(new BigDecimal("15050"))
                        .lines(List.of())
                        .build());
        when(payrollResultService.create(any())).thenReturn(1L);

        HrPayrollRun result = orchestrationService.simulate(1L, "PR1");

        assertEquals("2", result.getStatus());
        assertEquals(1, result.getEmployeeCount());
        assertEquals(0, result.getTotalGross().compareTo(new BigDecimal("20000")));
        assertEquals(0, result.getTotalNet().compareTo(new BigDecimal("15050")));
        verify(payrollResultService).create(any());
        // 试算不发布完成事件
        verify(eventPublisher, org.mockito.Mockito.never()).publishEvent(any());
    }

    @Test
    @DisplayName("确认 - 批量审批+发批次聚合事件(无个人字段)")
    void testConfirm_PublishesAggregatedEvent() {
        HrPayrollRun run = run("PR1", "2");
        run.setEmployeeCount(1);
        run.setTotalGross(new BigDecimal("20000"));
        run.setTotalDeduction(new BigDecimal("4950"));
        run.setTotalTax(new BigDecimal("550"));
        run.setTotalNet(new BigDecimal("15050"));
        when(runRepository.findByRunNoAndIsDeletedFalse("PR1")).thenReturn(Optional.of(run));

        HrPayrollRun result = orchestrationService.confirm(1L, "PR1", "admin");

        assertEquals("3", result.getStatus());
        verify(payrollResultService).batchApprove("202611", 1L, "admin");

        ArgumentCaptor<Object> captor = ArgumentCaptor.forClass(Object.class);
        verify(eventPublisher).publishEvent(captor.capture());
        PayrollRunCompletedEvent event = (PayrollRunCompletedEvent) captor.getValue();
        // 事件仅批次聚合,无个人字段(脱敏)
        assertEquals("PR1", event.runNo());
        assertEquals("202611", event.payrollPeriod());
        assertEquals(1, event.employeeCount());
        assertEquals(0, event.totalNet().compareTo(new BigDecimal("15050")));
        // record 无 employeeId/明细字段——编译期即保证,运行期断言聚合数字即可
    }

    @Test
    @DisplayName("修正 - 前次置 CORRECTION,新运行创建")
    void testCorrect_CreatesNewRun() {
        when(runRepository.findByRunNoAndIsDeletedFalse("PR1")).thenReturn(Optional.of(run("PR1", "3")));

        String newRunNo = orchestrationService.correct(1L, "PR1");

        assertNotNull(newRunNo);
        // 前次置 4
        ArgumentCaptor<HrPayrollRun> captor = ArgumentCaptor.forClass(HrPayrollRun.class);
        verify(runRepository, org.mockito.Mockito.times(2)).save(captor.capture());
        List<HrPayrollRun> saved = captor.getAllValues();
        assertEquals("4", saved.get(0).getStatus());
        assertEquals("1", saved.get(1).getStatus());
    }
}
