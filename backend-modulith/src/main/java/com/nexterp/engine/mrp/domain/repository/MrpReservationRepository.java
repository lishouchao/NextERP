package com.nexterp.engine.mrp.domain.repository;

import com.nexterp.engine.mrp.domain.model.MrpReservation;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * MRP 预留仓储
 *
 * @author NextERP
 */
public interface MrpReservationRepository extends TenantAwareRepository<MrpReservation> {

    List<MrpReservation> findByTenantIdAndMaterialIdAndPlantIdAndStatusAndIsDeletedFalse(
            Long tenantId, Long materialId, Long plantId, String status);

    List<MrpReservation> findByRefTypeAndRefIdAndIsDeletedFalse(String refType, Long refId);
}
