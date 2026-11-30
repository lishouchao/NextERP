package com.nexterp.engine.mrp.domain.repository;

import com.nexterp.engine.mrp.domain.model.MrpSupplyRecord;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * MRP 供给记录仓储
 *
 * @author NextERP
 */
public interface MrpSupplyRecordRepository extends TenantAwareRepository<MrpSupplyRecord> {

    List<MrpSupplyRecord> findByRunHeaderIdAndIsDeletedFalse(Long runHeaderId);
}
