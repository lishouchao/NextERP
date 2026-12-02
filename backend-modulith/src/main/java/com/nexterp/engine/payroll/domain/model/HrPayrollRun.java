package com.nexterp.engine.payroll.domain.model;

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
import java.time.LocalDateTime;

/**
 * 薪资运行目录 (对标 SAP HRPY_RGDIR)
 * 状态机: 1 RELEASED 释放 → 2 SIMULATED 试算 → 3 CONFIRMED 确认 → 4 CORRECTION 修正
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "hr_payroll_run", uniqueConstraints = @UniqueConstraint(
        name = "uk_hr_payroll_run_no", columnNames = {"run_no"}))
public class HrPayrollRun extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "run_no", length = 32, nullable = false)
    private String runNo;

    @Column(name = "batch_no", length = 32)
    private String batchNo;

    @Column(name = "payroll_year", nullable = false)
    private Integer payrollYear;

    @Column(name = "payroll_month", nullable = false)
    private Integer payrollMonth;

    /**
     * 期间 (YYYYMM)
     */
    @Column(name = "payroll_period", length = 6, nullable = false)
    private String payrollPeriod;

    @Column(name = "company_code", length = 4)
    private String companyCode;

    /**
     * 状态: 1 RELEASED / 2 SIMULATED / 3 CONFIRMED / 4 CORRECTION
     */
    @Column(name = "status", length = 2, nullable = false)
    private String status;

    @Column(name = "employee_count")
    private Integer employeeCount;

    @Column(name = "total_gross", precision = 19, scale = 2)
    private BigDecimal totalGross;

    @Column(name = "total_deduction", precision = 19, scale = 2)
    private BigDecimal totalDeduction;

    @Column(name = "total_tax", precision = 19, scale = 2)
    private BigDecimal totalTax;

    @Column(name = "total_net", precision = 19, scale = 2)
    private BigDecimal totalNet;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "finished_at")
    private LocalDateTime finishedAt;

    @Column(name = "confirmed_by", length = 50)
    private String confirmedBy;

    @Column(name = "error_message", length = 500)
    private String errorMessage;
}
