package com.orgmind.state;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * 指标(组织运营状态模型的度量)
 *
 * <p>M0 仅维护全量口径(window=total)与固定维度;时间窗聚合在 M1 引入。</p>
 */
@Entity
@Table(name = "state_metric", uniqueConstraints = @UniqueConstraint(
        name = "uk_state_metric_key", columnNames = {"tenant_id", "metric_key", "dims", "stat_window"}))
public class StateMetric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tenant_id", nullable = false)
    private Long tenantId = 0L;

    @Column(name = "metric_key", nullable = false, length = 128)
    private String metricKey;

    /** 维度(如 {"materialCode":"M01"});无维度为 {} */
    @Column(name = "dims", nullable = false, length = 512)
    private String dims = "{}";

    /** 统计窗口:M0 固定 total */
    @Column(name = "stat_window", nullable = false, length = 32)
    private String window = "total";

    @Column(name = "metric_value", nullable = false, precision = 20, scale = 4)
    private BigDecimal value = BigDecimal.ZERO;

    @Column(name = "computed_at", nullable = false)
    private Instant computedAt = Instant.now();

    protected StateMetric() {
    }

    public static StateMetric of(Long tenantId, String metricKey, String dims, BigDecimal value) {
        StateMetric metric = new StateMetric();
        metric.tenantId = tenantId == null ? 0L : tenantId;
        metric.metricKey = metricKey;
        metric.dims = dims == null ? "{}" : dims;
        metric.value = value;
        return metric;
    }

    public void adjust(BigDecimal delta) {
        this.value = this.value.add(delta);
        this.computedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public String getMetricKey() {
        return metricKey;
    }

    public String getDims() {
        return dims;
    }

    public String getWindow() {
        return window;
    }

    public BigDecimal getValue() {
        return value;
    }

    public Instant getComputedAt() {
        return computedAt;
    }
}
