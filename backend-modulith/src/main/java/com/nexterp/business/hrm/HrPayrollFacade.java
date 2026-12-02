package com.nexterp.business.hrm;

import com.nexterp.business.hrm.application.service.HrIt0008BasicPayService;
import com.nexterp.business.hrm.application.service.HrIt0591SocialInsuranceService;
import com.nexterp.business.hrm.application.service.HrIt0592HousingFundService;
import com.nexterp.business.hrm.domain.model.HrAttendanceSummary;
import com.nexterp.business.hrm.domain.model.HrIt0008BasicPay;
import com.nexterp.business.hrm.domain.model.HrSocialInsuranceConfig;
import com.nexterp.business.hrm.domain.model.HrWageType;
import com.nexterp.business.hrm.domain.model.HrmEmployee;
import com.nexterp.business.hrm.domain.repository.HrAttendanceSummaryRepository;
import com.nexterp.business.hrm.domain.repository.HrSocialInsuranceConfigRepository;
import com.nexterp.business.hrm.domain.repository.HrWageTypeRepository;
import com.nexterp.business.hrm.domain.repository.HrmEmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 薪资 Facade —— engine/payroll 与编排层读取 HR 主数据的唯一入口
 * (根包类默认即模块 API,对标 SupplyPriceFacade 先例)
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class HrPayrollFacade {

    private final HrmEmployeeRepository employeeRepository;
    private final HrWageTypeRepository wageTypeRepository;
    private final HrIt0008BasicPayService basicPayService;
    private final HrIt0591SocialInsuranceService socialInsuranceService;
    private final HrIt0592HousingFundService housingFundService;
    private final HrSocialInsuranceConfigRepository socialInsuranceConfigRepository;
    private final HrAttendanceSummaryRepository attendanceSummaryRepository;

    /**
     * 在职员工列表 (workStatus 1 在职)
     */
    public List<HrmEmployee> listActiveEmployees(Long tenantId) {
        return employeeRepository.findByWorkStatusAndTenantIdAndIsDeletedFalseOrderByEmployeeNoAsc(1, tenantId);
    }

    /**
     * 启用工资类型链 (按 sortOrder)
     */
    public List<HrWageType> listEnabledWageTypes(Long tenantId) {
        return wageTypeRepository.findByTenantIdAndStatusAndIsDeletedFalseOrderBySortOrderAsc(tenantId, 1);
    }

    /**
     * 员工当前 IT0008 工资
     */
    public Optional<HrIt0008BasicPay> getCurrentPay(Long employeeId) {
        return basicPayService.getCurrentPay(employeeId, LocalDate.now());
    }

    /**
     * 员工当前社保个人合计 (HrIt0591)
     */
    public BigDecimal getEmployeeSocialPersonal(Long employeeId) {
        return socialInsuranceService.getValidOnDate(employeeId, LocalDate.now())
                .map(it -> it.getTotalPersonal() != null ? it.getTotalPersonal() : BigDecimal.ZERO)
                .orElse(null);
    }

    /**
     * 员工当前公积金个人金额 (HrIt0592 各类型汇总)
     */
    public BigDecimal getEmployeeFundPersonal(Long employeeId) {
        return housingFundService.getTotalFundPersonal(employeeId, LocalDate.now());
    }

    /**
     * 城市社保配置 (取首条有效城市配置作快照)
     */
    public Optional<HrSocialInsuranceConfig> getInsuranceConfig(Long tenantId, String cityCode) {
        return socialInsuranceConfigRepository
                .findByCityCodeAndStatusAndIsDeletedFalse(cityCode, 1).stream()
                .findFirst();
    }

    /**
     * 月度考勤统计
     */
    public Optional<HrAttendanceSummary> getAttendanceSummary(Long employeeId, Integer year,
                                                             Integer month, Long tenantId) {
        return attendanceSummaryRepository
                .findByEmployeeIdAndStatYearAndStatMonthAndTenantIdAndIsDeletedFalse(
                        employeeId, year, month, tenantId);
    }
}
