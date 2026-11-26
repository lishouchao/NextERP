package com.orgmind.state;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 指标仓储
 */
public interface StateMetricRepository extends JpaRepository<StateMetric, Long> {

    Optional<StateMetric> findByTenantIdAndMetricKeyAndDimsAndWindow(Long tenantId, String metricKey, String dims, String window);

    List<StateMetric> findTop200ByMetricKeyOrderByMetricKeyAsc(String metricKey);

    List<StateMetric> findTop200ByTenantIdOrderByMetricKeyAsc(Long tenantId);
}
