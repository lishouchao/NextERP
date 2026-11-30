package com.nexterp.business.finance.domain.repository;

import com.nexterp.business.finance.domain.model.FiLedger;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.Optional;

/**
 * 分类账仓储
 *
 * @author NextERP
 */
public interface FiLedgerRepository extends TenantAwareRepository<FiLedger> {

    boolean existsByLedgerCodeAndTenantIdAndIsDeletedFalse(String ledgerCode, Long tenantId);

    Optional<FiLedger> findByLedgerCodeAndTenantIdAndIsDeletedFalse(String ledgerCode, Long tenantId);
}
