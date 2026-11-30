package com.nexterp.business.supply.domain.repository;

import com.nexterp.business.supply.domain.model.MmPurchaseOrderItm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 采购订单项仓储接口
 *
 * @author NextERP
 */
@Repository
public interface MmPurchaseOrderItmRepository extends JpaRepository<MmPurchaseOrderItm, Long> {

    /**
     * 按物料+工厂查询全部行 (MRP 在途计算用,配合已审批头过滤)
     */
    @Query("SELECT i FROM MmPurchaseOrderItm i, MmPurchaseOrderHdr h " +
           "WHERE i.poHdrId = h.id AND h.isDeleted = false AND h.tenantId = :tenantId " +
           "AND i.materialId = :materialId AND i.plantId = :plantId")
    List<MmPurchaseOrderItm> findByMaterialIdAndPlantIdAndTenantId(
            @Param("materialId") Long materialId, @Param("plantId") Long plantId,
            @Param("tenantId") Long tenantId);
}
