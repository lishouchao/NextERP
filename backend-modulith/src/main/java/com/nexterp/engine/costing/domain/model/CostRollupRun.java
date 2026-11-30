package com.nexterp.engine.costing.domain.model;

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

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 成本滚算运行头 (CKIS 估算头窄版:核算类型+成本日期+版本)
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cost_rollup_run")
public class CostRollupRun extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "material_id", nullable = false)
    private Long materialId;

    @Column(name = "material_code", length = 40)
    private String materialCode;

    @Column(name = "plant_code", length = 4)
    private String plantCode;

    @Column(name = "quantity", precision = 18, scale = 3, nullable = false)
    private BigDecimal quantity;

    @Column(name = "cost_date", nullable = false)
    private LocalDate costDate;

    /**
     * 估算版本
     */
    @Column(name = "cost_version", length = 8)
    private String costVersion;

    /**
     * 材料成本合计
     */
    @Column(name = "material_cost", precision = 19, scale = 2)
    private BigDecimal materialCost;

    /**
     * 人工成本合计
     */
    @Column(name = "labor_cost", precision = 19, scale = 2)
    private BigDecimal laborCost;

    /**
     * 制造费用合计 (机器+固定/变动制费)
     */
    @Column(name = "overhead_cost", precision = 19, scale = 2)
    private BigDecimal overheadCost;

    @Column(name = "total_cost", precision = 19, scale = 2)
    private BigDecimal totalCost;

    @Column(name = "unit_cost", precision = 19, scale = 4)
    private BigDecimal unitCost;

    @Column(name = "currency", length = 3)
    private String currency;
}
