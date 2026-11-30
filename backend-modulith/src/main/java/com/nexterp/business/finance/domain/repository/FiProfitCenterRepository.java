package com.nexterp.business.finance.domain.repository;

import com.nexterp.business.finance.domain.model.FiProfitCenter;
import com.nexterp.shared.data.repository.TenantAwareRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 利润中心主数据仓储
 *
 * @author NextERP
 */
public interface FiProfitCenterRepository extends TenantAwareRepository<FiProfitCenter> {

    List<FiProfitCenter> findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
            Long tenantId, Long controllingAreaId, String profitCenterCode);

    Optional<FiProfitCenter> findFirstByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalseOrderByValidFromDesc(
            Long tenantId, Long controllingAreaId, String profitCenterCode);

    Page<FiProfitCenter> findByTenantIdAndIsDeletedFalse(Long tenantId, Pageable pageable);
}
