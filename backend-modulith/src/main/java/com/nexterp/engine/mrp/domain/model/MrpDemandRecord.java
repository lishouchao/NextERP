package com.nexterp.engine.mrp.domain.model;

import com.nexterp.shared.data.entity.TenantAwareEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * MRP 需求记录 (S/4 PPH_DEMAND 对标)
 * 独立落表可解释可增量:每条需求一行,被供给覆盖后置 COVERED
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "mrp_demand_record", indexes = {
        @Index(name = "idx_mrp_demand_material", columnList = "tenant_id, material_id, plant_id, required_date"),
        @Index(name = "idx_mrp_demand_run", columnList = "run_header_id")})
public class MrpDemandRecord extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "run_header_id")
    private Long runHeaderId;

    @Column(name = "material_id", nullable = false)
    private Long materialId;

    @Column(name = "material_code", length = 40)
    private String materialCode;

    @Column(name = "plant_id", nullable = false)
    private Long plantId;

    /**
     * 需求类型: SD_ORDER / PP_ORDER / DEPENDENT(相关需求) / SAFETY_STOCK / RESERVATION
     */
    @Column(name = "demand_type", length = 20, nullable = false)
    private String demandType;

    @Column(name = "quantity", precision = 18, scale = 3, nullable = false)
    private BigDecimal quantity;

    @Column(name = "required_date", nullable = false)
    private LocalDate requiredDate;

    /**
     * 来源单据类型 (SO/PP_ORDER/PLANNED_ORDER)
     */
    @Column(name = "ref_type", length = 20)
    private String refType;

    @Column(name = "ref_id")
    private Long refId;

    @Column(name = "ref_item_id")
    private Long refItemId;

    /**
     * 状态: OPEN / COVERED
     */
    @Column(name = "status", length = 12, nullable = false)
    private String status;
}
