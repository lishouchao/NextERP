package com.nexterp.business.finance.domain.repository;

import com.nexterp.business.finance.domain.model.FiPostingRule;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * 自动记账规则仓储
 *
 * @author NextERP
 */
public interface FiPostingRuleRepository extends TenantAwareRepository<FiPostingRule> {

    List<FiPostingRule> findByBusinessEventAndTenantIdAndIsDeletedFalseOrderByLineItemAsc(
            String businessEvent, Long tenantId);

    boolean existsByBusinessEventAndTenantIdAndIsDeletedFalse(String businessEvent, Long tenantId);
}
