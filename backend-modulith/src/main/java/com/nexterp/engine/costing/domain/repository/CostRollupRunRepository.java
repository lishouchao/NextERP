package com.nexterp.engine.costing.domain.repository;

import com.nexterp.engine.costing.domain.model.CostRollupRun;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * 成本滚算运行头仓储
 *
 * @author NextERP
 */
public interface CostRollupRunRepository extends TenantAwareRepository<CostRollupRun> {

    List<CostRollupRun> findByMaterialIdAndTenantIdAndIsDeletedFalse(Long materialId, Long tenantId);
}
