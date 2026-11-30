package com.nexterp.business.supply.domain.repository;

import com.nexterp.business.supply.domain.model.MmPurchaseReqItm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MmPurchaseReqItmRepository extends JpaRepository<MmPurchaseReqItm, Long> {
    List<MmPurchaseReqItm> findByReqHdrIdOrderByPrItemAsc(Long reqHdrId);

    /**
     * 按物料+工厂查询行 (MRP 在途计算;行表无租户列,经头表过滤)
     */
    @Query("SELECT i FROM MmPurchaseReqItm i, MmPurchaseReqHdr h " +
           "WHERE i.reqHdrId = h.id AND h.isDeleted = false AND h.tenantId = :tenantId " +
           "AND i.materialId = :materialId AND i.plantId = :plantId")
    List<MmPurchaseReqItm> findByMaterialIdAndPlantIdAndTenantId(
            @Param("materialId") Long materialId, @Param("plantId") Long plantId,
            @Param("tenantId") Long tenantId);
}
