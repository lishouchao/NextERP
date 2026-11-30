package com.nexterp.business.controlling.domain.repository;

import com.nexterp.business.controlling.domain.model.CoLineItem;
import com.nexterp.shared.data.repository.TenantAwareRepository;

import java.util.List;

/**
 * CO 行项目仓储
 *
 * @author NextERP
 */
public interface CoLineItemRepository extends TenantAwareRepository<CoLineItem> {

    List<CoLineItem> findByTenantIdAndObjNrAndFiscalYearAndIsDeletedFalse(
            Long tenantId, String objNr, Integer fiscalYear);

    List<CoLineItem> findByTenantIdAndBusinessTransactionAndFiscalYearAndIsDeletedFalse(
            Long tenantId, String businessTransaction, Integer fiscalYear);
}
