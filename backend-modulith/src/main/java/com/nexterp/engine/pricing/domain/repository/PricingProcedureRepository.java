package com.nexterp.engine.pricing.domain.repository;

import com.nexterp.engine.pricing.domain.model.PricingProcedure;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.Optional;

/**
 * 定价过程主表仓储
 *
 * @author NextERP
 */
public interface PricingProcedureRepository extends TenantAwareRepository<PricingProcedure> {

    boolean existsByProcedureCodeAndTenantIdAndIsDeletedFalse(String procedureCode, Long tenantId);

    Optional<PricingProcedure> findByProcedureCodeAndTenantIdAndIsDeletedFalse(String procedureCode, Long tenantId);
}
