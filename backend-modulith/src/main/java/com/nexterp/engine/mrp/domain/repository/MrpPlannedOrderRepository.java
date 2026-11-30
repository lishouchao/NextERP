package com.nexterp.engine.mrp.domain.repository;

import com.nexterp.engine.mrp.domain.model.MrpPlannedOrder;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * MRP 计划订单仓储
 *
 * @author NextERP
 */
public interface MrpPlannedOrderRepository extends TenantAwareRepository<MrpPlannedOrder> {

    List<MrpPlannedOrder> findByTenantIdAndStatusAndIsDeletedFalse(Long tenantId, String status);

    List<MrpPlannedOrder> findByRunHeaderIdAndIsDeletedFalse(Long runHeaderId);
}
