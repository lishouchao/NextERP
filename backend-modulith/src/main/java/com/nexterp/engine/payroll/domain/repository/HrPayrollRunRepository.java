package com.nexterp.engine.payroll.domain.repository;

import com.nexterp.engine.payroll.domain.model.HrPayrollRun;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;
import java.util.Optional;

/**
 * 薪资运行目录仓储
 *
 * @author NextERP
 */
public interface HrPayrollRunRepository extends TenantAwareRepository<HrPayrollRun> {

    Optional<HrPayrollRun> findByRunNoAndIsDeletedFalse(String runNo);

    List<HrPayrollRun> findByPayrollPeriodAndCompanyCodeAndIsDeletedFalse(String payrollPeriod, String companyCode);

    List<HrPayrollRun> findByTenantIdAndIsDeletedFalseOrderByStartedAtDesc(Long tenantId);
}
