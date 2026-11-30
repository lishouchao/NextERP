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
 * MRP 计划订单 (对标 SAP PLAF)
 * 自制料(MRP 引擎产出)的计划生产供给;采购料由编排器转采购申请后回链 CONVERTED
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "mrp_planned_order", indexes = {
        @Index(name = "idx_mrp_planned_material", columnList = "tenant_id, material_id, status")})
public class MrpPlannedOrder extends TenantAwareEntity {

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
     * 订单类型: PURCHASE(应转采购申请) / PRODUCTION(计划生产)
     */
    @Column(name = "order_type", length = 16, nullable = false)
    private String orderType;

    @Column(name = "quantity", precision = 18, scale = 3, nullable = false)
    private BigDecimal quantity;

    /**
     * 开始日 (需求日 - 提前期)
     */
    @Column(name = "start_date")
    private LocalDate startDate;

    /**
     * 完成日 (=需求日)
     */
    @Column(name = "finish_date", nullable = false)
    private LocalDate finishDate;

    /**
     * 状态: OPEN / CONVERTED(已转采购申请) / CANCELLED(重跑作废)
     */
    @Column(name = "status", length = 12, nullable = false)
    private String status;

    @Column(name = "converted_ref_type", length = 20)
    private String convertedRefType;

    @Column(name = "converted_ref_id")
    private Long convertedRefId;

    @Column(name = "remark", length = 200)
    private String remark;
}
