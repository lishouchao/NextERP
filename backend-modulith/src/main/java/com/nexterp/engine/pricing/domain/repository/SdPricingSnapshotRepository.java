package com.nexterp.engine.pricing.domain.repository;

import com.nexterp.engine.pricing.domain.model.SdPricingSnapshot;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * 凭证定价快照仓储
 *
 * @author NextERP
 */
public interface SdPricingSnapshotRepository extends TenantAwareRepository<SdPricingSnapshot> {

    List<SdPricingSnapshot> findByHdrTypeAndHdrIdAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
            String hdrType, Long hdrId, Long tenantId);

    List<SdPricingSnapshot> findByHdrTypeAndHdrIdAndItmIdAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
            String hdrType, Long hdrId, Long itmId, Long tenantId);
}
