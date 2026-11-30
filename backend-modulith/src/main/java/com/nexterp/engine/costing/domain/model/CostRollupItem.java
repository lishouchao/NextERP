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

/**
 * 成本滚算行 (CKIS 形态:成本类别+固定/可变拆分)
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cost_rollup_item")
public class CostRollupItem extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rollup_run_id", nullable = false)
    private Long rollupRunId;

    /**
     * 成本类别: 01-直接材料 02-人工 03-制造费用
     */
    @Column(name = "cost_category", length = 2, nullable = false)
    private String costCategory;

    /**
     * 来源类型: MATERIAL / LABOR / MACHINE / OVERHEAD
     */
    @Column(name = "source_type", length = 16)
    private String sourceType;

    /**
     * 来源明细 (组件物料/工序号)
     */
    @Column(name = "source_ref", length = 60)
    private String sourceRef;

    @Column(name = "fixed_cost", precision = 19, scale = 2)
    private BigDecimal fixedCost;

    @Column(name = "variable_cost", precision = 19, scale = 2)
    private BigDecimal variableCost;

    @Column(name = "total_cost", precision = 19, scale = 2)
    private BigDecimal totalCost;
}
