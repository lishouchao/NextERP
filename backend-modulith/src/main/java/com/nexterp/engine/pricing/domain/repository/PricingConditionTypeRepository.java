package com.nexterp.engine.pricing.domain.repository;

import com.nexterp.engine.pricing.domain.model.PricingConditionType;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.Optional;

/**
 * 条件类型定义仓储
 *
 * @author NextERP
 */
public interface PricingConditionTypeRepository extends TenantAwareRepository<PricingConditionType> {

    boolean existsByConditionTypeCodeAndTenantIdAndIsDeletedFalse(String conditionTypeCode, Long tenantId);

    Optional<PricingConditionType> findByConditionTypeCodeAndTenantIdAndIsDeletedFalse(
            String conditionTypeCode, Long tenantId);
}
