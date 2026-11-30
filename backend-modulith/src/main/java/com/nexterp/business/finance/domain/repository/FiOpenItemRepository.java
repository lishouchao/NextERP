package com.nexterp.business.finance.domain.repository;

import com.nexterp.business.finance.domain.model.FiOpenItem;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * AR/AP 未清项仓储
 *
 * @author NextERP
 */
public interface FiOpenItemRepository extends TenantAwareRepository<FiOpenItem> {

    List<FiOpenItem> findByTenantIdAndOpenItemTypeAndClearingStatusAndIsDeletedFalse(
            Long tenantId, String openItemType, String clearingStatus);

    /**
     * 按凭证行三键定位 (清账)
     */
    java.util.Optional<FiOpenItem> findByTenantIdAndRefFiscalYearAndRefEntryIdAndRefLineItemAndIsDeletedFalse(
            Long tenantId, Integer refFiscalYear, Long refEntryId, Integer refLineItem);
}
