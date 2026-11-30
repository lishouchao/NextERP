package com.nexterp.business.finance.domain.repository;

import com.nexterp.business.finance.domain.model.FiCompany;
import com.nexterp.shared.data.repository.TenantAwareRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * 公司代码主数据仓储
 *
 * @author NextERP
 */
public interface FiCompanyRepository extends TenantAwareRepository<FiCompany> {

    boolean existsByCompanyCodeAndTenantIdAndIsDeletedFalse(String companyCode, Long tenantId);

    Optional<FiCompany> findByCompanyCodeAndTenantIdAndIsDeletedFalse(String companyCode, Long tenantId);

    Page<FiCompany> findByTenantIdAndIsDeletedFalse(Long tenantId, Pageable pageable);

    long countByTenantIdAndIsDeletedFalse(Long tenantId);
}
