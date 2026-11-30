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
 * MRP 预留 (对标 SAP RESB)
 * 生产订单/BOM 展开对库存的占用量;净需求计算时扣减
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "mrp_reservation", indexes = {
        @Index(name = "idx_mrp_reservation_material", columnList = "tenant_id, material_id, status"),
        @Index(name = "idx_mrp_reservation_ref", columnList = "ref_type, ref_id")})
public class MrpReservation extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "material_id", nullable = false)
    private Long materialId;

    @Column(name = "material_code", length = 40)
    private String materialCode;

    /**
     * 工厂 (生产订单无工厂字段时可为空;MRP 运行时预留扣减按物料聚合)
     */
    @Column(name = "plant_id")
    private Long plantId;

    /**
     * 预留数量 (含废品放大后)
     */
    @Column(name = "quantity", precision = 18, scale = 3, nullable = false)
    private BigDecimal quantity;

    /**
     * 已领用量 (发料过账累加)
     */
    @Column(name = "withdrawn_qty", precision = 18, scale = 3)
    @Builder.Default
    private BigDecimal withdrawnQty = BigDecimal.ZERO;

    @Column(name = "reservation_date", nullable = false)
    private LocalDate reservationDate;

    /**
     * 来源类型: PP_ORDER / PLANNED_ORDER
     */
    @Column(name = "ref_type", length = 20, nullable = false)
    private String refType;

    @Column(name = "ref_id", nullable = false)
    private Long refId;

    @Column(name = "ref_item_id")
    private Long refItemId;

    /**
     * 状态: OPEN / PARTIALLY_ISSUED / CLOSED / CANCELLED
     */
    @Column(name = "status", length = 20, nullable = false)
    private String status;
}
