package com.nexterp.engine.pricing.domain.repository;

import com.nexterp.engine.pricing.domain.model.PricingAccessStep;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * 存取序列步骤仓储
 *
 * @author NextERP
 */
public interface PricingAccessStepRepository extends TenantAwareRepository<PricingAccessStep> {

    List<PricingAccessStep> findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
            String accessSequenceCode, Long tenantId);
}
