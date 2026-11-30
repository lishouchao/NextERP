package com.nexterp.engine.pricing.domain.model;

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

/**
 * 条件类型定义
 * 对标 SAP T685 (KSCHL → 存取序列 + 计算类型 + 类别)
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pricing_condition_type", uniqueConstraints = @UniqueConstraint(
        name = "uk_pricing_cond_type_tenant_code",
        columnNames = {"tenant_id", "condition_type_code"}))
public class PricingConditionType extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 条件类型编码 (对标 T685.KSCHL: PR00/K004/KF00/MWST)
     */
    @Column(name = "condition_type_code", length = 8, nullable = false)
    private String conditionTypeCode;

    @Column(name = "condition_type_name", length = 100, nullable = false)
    private String conditionTypeName;

    /**
     * 存取序列编码 (可空 = 不走存取序列,手工录入)
     */
    @Column(name = "access_sequence_code", length = 8)
    private String accessSequenceCode;

    /**
     * 计算类型: A-百分比(基值×rate) B-固定额(amount 为单价) C-数量×单价
     */
    @Column(name = "calculation_type", length = 1, nullable = false)
    private String calculationType;

    /**
     * 条件类别: P-定价 D-折扣 F-运费 T-税
     */
    @Column(name = "cond_class", length = 1, nullable = false)
    private String condClass;

    /**
     * 统计项 (产出步骤行但不进净额)
     */
    @Column(name = "is_statistics", nullable = false)
    @Builder.Default
    private Boolean isStatistics = false;

    /**
     * 强制条件 (缺失时定价失败)
     */
    @Column(name = "is_mandatory", nullable = false)
    @Builder.Default
    private Boolean isMandatory = false;

    /**
     * 允许手工条件行
     */
    @Column(name = "is_manual", nullable = false)
    @Builder.Default
    private Boolean isManual = false;
}
