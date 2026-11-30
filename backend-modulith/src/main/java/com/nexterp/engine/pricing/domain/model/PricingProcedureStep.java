package com.nexterp.engine.pricing.domain.model;

import com.nexterp.shared.data.entity.TenantAwareEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * 定价过程步骤
 * 对标 SAP T683S:过程由步骤序列构成,每步执行一个条件类型
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pricing_procedure_step")
public class PricingProcedureStep extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 定价过程编码
     */
    @Column(name = "procedure_code", length = 8, nullable = false)
    private String procedureCode;

    /**
     * 步骤号 (10/20/…)
     */
    @Column(name = "step_no", nullable = false)
    private Integer stepNo;

    /**
     * 条件类型编码 (对标 T683S.KSCHL)
     */
    @Column(name = "condition_type_code", length = 8, nullable = false)
    private String conditionTypeCode;

    /**
     * 小计键 (可空;如 "01" 净值小计,供后续步骤作基值)
     */
    @Column(name = "sub_total_key", length = 4)
    private String subTotalKey;

    /**
     * 是否启用
     */
    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;
}
