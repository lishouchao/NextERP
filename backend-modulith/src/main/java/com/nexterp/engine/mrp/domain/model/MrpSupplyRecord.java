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
 * MRP 供给记录 (S/4 PPH_SUPPLY 对标)
 * 库存/在途/计划供给逐条落表,与需求记录按日期序覆盖
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "mrp_supply_record", indexes = {
        @Index(name = "idx_mrp_supply_material", columnList = "tenant_id, material_id, plant_id, available_date"),
        @Index(name = "idx_mrp_supply_run", columnList = "run_header_id")})
public class MrpSupplyRecord extends TenantAwareEntity {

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
     * 供给类型: STOCK(现有库存) / PO_OPEN(采购订单开放量) / PR_OPEN(已批准申请) / PLANNED_ORDER(计划供给)
     */
    @Column(name = "supply_type", length = 16, nullable = false)
    private String supplyType;

    @Column(name = "quantity", precision = 18, scale = 3, nullable = false)
    private BigDecimal quantity;

    @Column(name = "available_date", nullable = false)
    private LocalDate availableDate;

    @Column(name = "ref_type", length = 20)
    private String refType;

    @Column(name = "ref_id")
    private Long refId;

    /**
     * 状态: OPEN / CONSUMED
     */
    @Column(name = "status", length = 12, nullable = false)
    private String status;
}
