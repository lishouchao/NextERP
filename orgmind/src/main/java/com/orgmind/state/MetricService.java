package com.orgmind.state;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 指标服务:增量调整(事件驱动累加)。
 */
@Service
public class MetricService {

    private final StateMetricRepository repository;

    public MetricService(StateMetricRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void adjust(Long tenantId, String metricKey, BigDecimal delta) {
        if (delta == null) {
            return;
        }
        Long tenant = tenantId == null ? 0L : tenantId;
        StateMetric metric = repository
                .findByTenantIdAndMetricKeyAndDimsAndWindow(tenant, metricKey, "{}", "total")
                .orElseGet(() -> StateMetric.of(tenant, metricKey, "{}", BigDecimal.ZERO));
        metric.adjust(delta);
        repository.save(metric);
    }
}
