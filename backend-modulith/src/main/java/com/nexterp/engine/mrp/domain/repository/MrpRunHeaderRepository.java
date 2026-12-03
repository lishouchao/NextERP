package com.nexterp.engine.mrp.domain.repository;

import com.nexterp.engine.mrp.domain.model.MrpRunHeader;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;
import java.util.Optional;

/**
 * MRP 运行头仓储
 *
 * @author NextERP
 */
public interface MrpRunHeaderRepository extends TenantAwareRepository<MrpRunHeader> {

    Optional<MrpRunHeader> findByRunNoAndIsDeletedFalse(String runNo);

    List<MrpRunHeader> findByTenantIdAndIsDeletedFalseOrderByStartedAtDesc(Long tenantId);
}
