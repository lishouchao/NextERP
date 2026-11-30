package com.nexterp.business.finance.domain.repository;

import com.nexterp.business.finance.domain.model.FiControllingArea;
import com.nexterp.shared.data.repository.TenantAwareRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * 控制范围主数据仓储
 *
 * @author NextERP
 */
public interface FiControllingAreaRepository extends TenantAwareRepository<FiControllingArea> {

    boolean existsByControllingAreaCodeAndTenantIdAndIsDeletedFalse(String controllingAreaCode, Long tenantId);

    Optional<FiControllingArea> findByControllingAreaCodeAndTenantIdAndIsDeletedFalse(
            String controllingAreaCode, Long tenantId);

    Page<FiControllingArea> findByTenantIdAndIsDeletedFalse(Long tenantId, Pageable pageable);
}
