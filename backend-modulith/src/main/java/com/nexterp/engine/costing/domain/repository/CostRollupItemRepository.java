package com.nexterp.engine.costing.domain.repository;

import com.nexterp.engine.costing.domain.model.CostRollupItem;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * 成本滚算行仓储
 *
 * @author NextERP
 */
public interface CostRollupItemRepository extends TenantAwareRepository<CostRollupItem> {

    List<CostRollupItem> findByRollupRunIdAndIsDeletedFalse(Long rollupRunId);
}
