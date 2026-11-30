package com.nexterp.engine.pricing.domain.repository;

import com.nexterp.engine.pricing.domain.model.PricingProcedureStep;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * 定价过程步骤仓储
 *
 * @author NextERP
 */
public interface PricingProcedureStepRepository extends TenantAwareRepository<PricingProcedureStep> {

    List<PricingProcedureStep> findByProcedureCodeAndTenantIdAndIsDeletedFalseAndIsActiveTrueOrderByStepNoAsc(
            String procedureCode, Long tenantId);
}
