package com.nexterp.business.hrm.domain.model;

import com.nexterp.shared.data.entity.TenantAwareEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

/**
 * 月度考勤统计 (薪资计算的考勤输入,本期手工录入;考勤自动统计列后续)
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "hr_attendance_summary", uniqueConstraints = @UniqueConstraint(
        name = "uk_hr_attendance_summary", columnNames = {"tenant_id", "employee_id", "stat_year", "stat_month"}))
public class HrAttendanceSummary extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_id", nullable = false)
    private Long employeeId;

    @Column(name = "employee_no", length = 50)
    private String employeeNo;

    @Column(name = "stat_year", nullable = false)
    private Integer statYear;

    @Column(name = "stat_month", nullable = false)
    private Integer statMonth;

    @Column(name = "company_code", length = 4)
    private String companyCode;

    @Column(name = "work_days", precision = 5, scale = 1)
    private BigDecimal workDays;

    @Column(name = "absence_days", precision = 5, scale = 1)
    private BigDecimal absenceDays;

    /**
     * 工作日加班小时 (1.5 倍)
     */
    @Column(name = "overtime_hours_normal", precision = 7, scale = 2)
    private BigDecimal overtimeHoursNormal;

    /**
     * 周末加班小时 (2 倍)
     */
    @Column(name = "overtime_hours_weekend", precision = 7, scale = 2)
    private BigDecimal overtimeHoursWeekend;

    /**
     * 法定假日加班小时 (3 倍)
     */
    @Column(name = "overtime_hours_holiday", precision = 7, scale = 2)
    private BigDecimal overtimeHoursHoliday;

    /**
     * 员工月度个税专项附加扣除总额 (HR 按标准×家属数推算录入)
     */
    @Column(name = "tax_deduction_monthly", precision = 12, scale = 2)
    private BigDecimal taxDeductionMonthly;
}
