package com.nexterp.engine.payroll.domain.repository;

import com.nexterp.engine.payroll.domain.model.HrTaxBracket;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * 个税税率表仓储
 *
 * @author NextERP
 */
public interface HrTaxBracketRepository extends TenantAwareRepository<HrTaxBracket> {

    List<HrTaxBracket> findByTaxYearAndTenantIdAndIsDeletedFalseOrderByBracketLevelAsc(Integer taxYear, Long tenantId);
}
