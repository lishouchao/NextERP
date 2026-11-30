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
 * 存取序列步骤
 * T682+T682I 合一:每步指向一个维度组合,按 stepNo 顺序降特异性检索
 * 匹配规则:fieldName 等值命中,null 维度通配;required 维度必须命中
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pricing_access_step")
public class PricingAccessStep extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 存取序列编码
     */
    @Column(name = "access_sequence_code", length = 8, nullable = false)
    private String accessSequenceCode;

    /**
     * 步骤号 (10/20/…,小号先检索 = 更特异)
     */
    @Column(name = "step_no", nullable = false)
    private Integer stepNo;

    /**
     * 维度字段名 (customerId/materialId/salesOrgId/distributionChannel)
     */
    @Column(name = "field_name", length = 32, nullable = false)
    private String fieldName;

    /**
     * 该维度是否必须命中 (请求中该维度缺失时本步骤跳过)
     */
    @Column(name = "is_required", nullable = false)
    @Builder.Default
    private Boolean isRequired = true;
}
