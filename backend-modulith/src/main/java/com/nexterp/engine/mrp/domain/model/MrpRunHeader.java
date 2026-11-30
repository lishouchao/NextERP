package com.nexterp.engine.mrp.domain.model;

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

import java.time.LocalDateTime;

/**
 * MRP 运行头 (快照性质,一次 Run 的统计与范围)
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "mrp_run_header", uniqueConstraints = @UniqueConstraint(
        name = "uk_mrp_run_no", columnNames = {"run_no"}))
public class MrpRunHeader extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 运行号 ("MRP" + 时间戳)
     */
    @Column(name = "run_no", length = 32, nullable = false)
    private String runNo;

    /**
     * 范围 (JSON: plantIds/mrpControllers/materialIds)
     */
    @Column(name = "scope_json", columnDefinition = "TEXT")
    private String scopeJson;

    /**
     * 状态: RUNNING / COMPLETED / FAILED
     */
    @Column(name = "status", length = 16, nullable = false)
    private String status;

    @Column(name = "material_count")
    private Integer materialCount;

    @Column(name = "demand_count")
    private Integer demandCount;

    @Column(name = "supply_count")
    private Integer supplyCount;

    @Column(name = "planned_order_count")
    private Integer plannedOrderCount;

    @Column(name = "pr_count")
    private Integer prCount;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "finished_at")
    private LocalDateTime finishedAt;

    @Column(name = "error_message", length = 500)
    private String errorMessage;
}
