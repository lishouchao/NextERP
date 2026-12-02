package com.nexterp.business.hrm.domain.repository;

import com.nexterp.business.hrm.domain.model.HrAttendanceSummary;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;
import java.util.Optional;

/**
 * 月度考勤统计仓储
 *
 * @author NextERP
 */
public interface HrAttendanceSummaryRepository extends TenantAwareRepository<HrAttendanceSummary> {

    Optional<HrAttendanceSummary> findByEmployeeIdAndStatYearAndStatMonthAndTenantIdAndIsDeletedFalse(
            Long employeeId, Integer statYear, Integer statMonth, Long tenantId);

    List<HrAttendanceSummary> findByStatYearAndStatMonthAndTenantIdAndIsDeletedFalse(
            Integer statYear, Integer statMonth, Long tenantId);
}
