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

/**
 * 个税累进税率表 (年度综合所得税率,按年版本化)
 * 月度换算简化:月应税×12 查本表,月税=(年税基×rate−速算扣除)/12
 * 累计预扣(个税法正式算法)列后续迭代
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "hr_tax_bracket", uniqueConstraints = @UniqueConstraint(
        name = "uk_hr_tax_bracket", columnNames = {"tenant_id", "tax_year", "bracket_level"}))
public class HrTaxBracket extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 税务年度 (版本化)
     */
    @Column(name = "tax_year", nullable = false)
    private Integer taxYear;

    /**
     * 档位级 (1-7)
     */
    @Column(name = "bracket_level", nullable = false)
    private Integer bracketLevel;

    /**
     * 下限 (含)
     */
    @Column(name = "lower_bound", precision = 19, scale = 2, nullable = false)
    private BigDecimal lowerBound;

    /**
     * 上限 (不含;最高档为空=无穷)
     */
    @Column(name = "upper_bound", precision = 19, scale = 2)
    private BigDecimal upperBound;

    /**
     * 税率 (百分数: 3/10/20/25/30/35/45)
     */
    @Column(name = "rate", precision = 5, scale = 2, nullable = false)
    private BigDecimal rate;

    /**
     * 速算扣除数
     */
    @Column(name = "quick_deduction", precision = 19, scale = 2, nullable = false)
    private BigDecimal quickDeduction;
}
