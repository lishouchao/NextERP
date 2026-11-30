package com.nexterp.engine.mrp.domain.repository;

import com.nexterp.engine.mrp.domain.model.MrpDemandRecord;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * MRP 需求记录仓储
 *
 * @author NextERP
 */
public interface MrpDemandRecordRepository extends TenantAwareRepository<MrpDemandRecord> {

    List<MrpDemandRecord> findByRunHeaderIdAndIsDeletedFalse(Long runHeaderId);

    List<MrpDemandRecord> findByMaterialIdAndPlantIdAndStatusAndIsDeletedFalseOrderByRequiredDateAsc(
            Long materialId, Long plantId, String status);

    List<MrpDemandRecord> findByRefTypeAndRefIdAndIsDeletedFalse(String refType, Long refId);
}
