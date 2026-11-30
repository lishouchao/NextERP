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
 * 定价过程主表
 * 对标 SAP T683 (KALSM)
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pricing_procedure", uniqueConstraints = @UniqueConstraint(
        name = "uk_pricing_procedure_tenant_code",
        columnNames = {"tenant_id", "procedure_code"}))
public class PricingProcedure extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 定价过程编码 (对标 T683.KALSM: RVAA01)
     */
    @Column(name = "procedure_code", length = 8, nullable = false)
    private String procedureCode;

    @Column(name = "procedure_name", length = 100, nullable = false)
    private String procedureName;

    @Column(name = "description", length = 200)
    private String description;
}
