package com.nexterp.engine.payroll.domain.model;

import com.nexterp.shared.data.entity.TenantAwareEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

/**
 * 个税专项附加扣除标准 (版本化:按 validFrom/validTo 有效期)
 * 员工级月度扣除总额由 HR 按 标准×家属数 推算后录入 HrAttendanceSummary.taxDeductionMonthly
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "hr_tax_deduction_config")
public class HrTaxDeductionConfig extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 扣除类型: 1 子女教育 / 2 继续教育 / 3 大病医疗 / 4 住房贷款利息
     *          / 5 住房租金 / 6 赡养老人 / 7 3岁以下婴幼儿照护
     */
    @Column(name = "deduction_type", nullable = false)
    private Integer deductionType;

    @Column(name = "deduction_name", length = 50, nullable = false)
    private String deductionName;

    /**
     * 月度扣除标准 (大病医疗为年限额,按月摊列 0 供参考)
     */
    @Column(name = "monthly_amount", precision = 12, scale = 2, nullable = false)
    private BigDecimal monthlyAmount;

    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom;

    @Column(name = "valid_to", nullable = false)
    private LocalDate validTo;
}
