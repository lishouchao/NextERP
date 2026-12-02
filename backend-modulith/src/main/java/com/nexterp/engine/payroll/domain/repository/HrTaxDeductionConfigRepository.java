package com.nexterp.engine.payroll.domain.repository;

import com.nexterp.engine.payroll.domain.model.HrTaxDeductionConfig;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * 专项附加扣除标准仓储
 *
 * @author NextERP
 */
public interface HrTaxDeductionConfigRepository extends TenantAwareRepository<HrTaxDeductionConfig> {

    List<HrTaxDeductionConfig> findByTenantIdAndIsDeletedFalse(Long tenantId);
}
