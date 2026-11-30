package com.nexterp.business.supply.application.service;

import com.nexterp.business.supply.domain.model.MmMaterialPlant;
import com.nexterp.business.supply.domain.model.MmPurchaseOrderHdr;
import com.nexterp.business.supply.domain.model.MmPurchaseOrderItm;
import com.nexterp.business.supply.domain.model.MmPurchaseReqItm;
import com.nexterp.business.supply.domain.model.MmStock;
import com.nexterp.business.supply.domain.repository.MmMaterialPlantRepository;
import com.nexterp.business.supply.domain.repository.MmPurchaseOrderHdrRepository;
import com.nexterp.business.supply.domain.repository.MmPurchaseOrderItmRepository;
import com.nexterp.business.supply.domain.repository.MmPurchaseReqItmRepository;
import com.nexterp.business.supply.domain.repository.MmStockRepository;
import com.nexterp.business.supply.event.MrpPlannedOrderCreatedEvent;
import com.nexterp.business.supply.event.MrpRunCompletedEvent;
import com.nexterp.business.supply.event.RequisitionAutoCreatedEvent;
import com.nexterp.engine.mrp.application.service.MrpEngineService;
import com.nexterp.engine.mrp.domain.model.MrpDemandRecord;
import com.nexterp.engine.mrp.domain.model.MrpPlannedOrder;
import com.nexterp.engine.mrp.domain.model.MrpRunHeader;
import com.nexterp.engine.mrp.domain.model.MrpSupplyRecord;
import com.nexterp.engine.mrp.domain.repository.MrpDemandRecordRepository;
import com.nexterp.engine.mrp.domain.repository.MrpPlannedOrderRepository;
import com.nexterp.engine.mrp.domain.repository.MrpReservationRepository;
import com.nexterp.engine.mrp.domain.repository.MrpRunHeaderRepository;
import com.nexterp.engine.mrp.domain.repository.MrpSupplyRecordRepository;
import com.nexterp.engine.mrp.dto.MaterialNettingInput;
import com.nexterp.engine.mrp.dto.NettingOutput;
import com.nexterp.engine.mrp.dto.ReceiptProposal;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * MRP 编排服务 —— 供需数据采集 → 引擎净需求 → 缺口分流(E 出 PR / F 出计划订单)
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MrpOrchestrationService {

    private final MrpRunHeaderRepository runHeaderRepository;
    private final MrpDemandRecordRepository demandRecordRepository;
    private final MrpSupplyRecordRepository supplyRecordRepository;
    private final MrpPlannedOrderRepository plannedOrderRepository;
    private final MrpReservationRepository reservationRepository;
    private final MrpEngineService mrpEngineService;
    private final MmStockRepository stockRepository;
    private final MmMaterialPlantRepository materialPlantRepository;
    private final MmPurchaseOrderHdrRepository purchaseOrderHdrRepository;
    private final MmPurchaseOrderItmRepository purchaseOrderItmRepository;
    private final MmPurchaseReqItmRepository purchaseReqItmRepository;
    private final com.nexterp.business.supply.application.service.MmPurchaseReqService purchaseReqService;
    private final ApplicationEventPublisher eventPublisher;

    /**
     * 执行 MRP Run
     *
     * @param tenantId        租户
     * @param plantIds        工厂范围(空=全部有 MRP 参数的物料工厂)
     * @param mrpControllers  MRP 控制员范围(可选)
     */
    @Transactional(rollbackFor = Exception.class)
    public String runMrp(Long tenantId, List<Long> plantIds, List<String> mrpControllers) {
        // 1. 幂等:取消前次 OPEN 计划订单
        cancelPreviousOpenPlannedOrders(tenantId);

        // 2. 建运行头
        MrpRunHeader header = MrpRunHeader.builder()
                .runNo(generateRunNo())
                .status("RUNNING")
                .startedAt(java.time.LocalDateTime.now())
                .scopeJson(buildScopeJson(plantIds, mrpControllers))
                .tenantId(tenantId)
                .build();
        header = runHeaderRepository.save(header);

        try {
            // 3. 取 MRP 参数物料清单(范围过滤)
            List<MmMaterialPlant> materials = loadMrpMaterials(tenantId, plantIds, mrpControllers);
            if (materials.isEmpty()) {
                throw new BusinessException("范围内无 MRP 参数物料(请先维护 MmMaterialPlant MRP 字段)");
            }

            int demandCount = 0;
            int supplyCount = 0;
            int plannedCount = 0;
            int prCount = 0;
            List<MrpRunCompletedEvent.ShortageLine> shortages = new ArrayList<>();

            // 4. 逐物料净需求
            Map<Long, List<MmPurchaseOrderItm>> poItemsByMaterial = null;
            for (MmMaterialPlant mp : materials) {
                MaterialNettingInput input = buildNettingInput(tenantId, mp);
                if (input.getDemands().isEmpty()) {
                    continue;
                }

                persistDemands(header.getId(), input);
                persistSupplies(header.getId(), input);
                demandCount += input.getDemands().size();
                supplyCount += input.getSupplies().size();

                NettingOutput output = mrpEngineService.netRequirement(input);

                // 5. 缺口分流
                if (output.getNetRequirement().compareTo(BigDecimal.ZERO) > 0
                        && !output.getReceiptProposals().isEmpty()) {
                    shortages.add(new MrpRunCompletedEvent.ShortageLine(
                            mp.getMaterialId(), null, mp.getPlantId(),
                            output.getNetRequirement(),
                            earliestProposalDate(output.getReceiptProposals())));

                    for (ReceiptProposal proposal : output.getReceiptProposals()) {
                        if ("E".equals(mp.getProcurementType())) {
                            Long prId = convertToPurchaseReq(tenantId, mp, proposal, header.getRunNo());
                            prCount++;
                            eventPublisher.publishEvent(new RequisitionAutoCreatedEvent(
                                    prId, null, mp.getMaterialId(), proposal.getQuantity(),
                                    header.getRunNo(), tenantId));
                        } else {
                            MrpPlannedOrder plannedOrder = MrpPlannedOrder.builder()
                                    .runHeaderId(header.getId())
                                    .materialId(mp.getMaterialId())
                                    .plantId(mp.getPlantId())
                                    .orderType("PRODUCTION")
                                    .quantity(proposal.getQuantity())
                                    .startDate(proposal.getStartDate())
                                    .finishDate(proposal.getFinishDate())
                                    .status("OPEN")
                                    .remark("MRP:" + header.getRunNo())
                                    .tenantId(tenantId)
                                    .build();
                            plannedOrder = plannedOrderRepository.save(plannedOrder);
                            plannedCount++;
                            eventPublisher.publishEvent(new MrpPlannedOrderCreatedEvent(
                                    plannedOrder.getId(), header.getId(), mp.getMaterialId(), null,
                                    mp.getPlantId(), plannedOrder.getQuantity(),
                                    plannedOrder.getFinishDate(), tenantId));
                        }
                    }
                }
            }

            // 6. 完成运行头
            header.setStatus("COMPLETED");
            header.setMaterialCount(materials.size());
            header.setDemandCount(demandCount);
            header.setSupplyCount(supplyCount);
            header.setPlannedOrderCount(plannedCount);
            header.setPrCount(prCount);
            header.setFinishedAt(java.time.LocalDateTime.now());
            runHeaderRepository.save(header);

            eventPublisher.publishEvent(new MrpRunCompletedEvent(
                    header.getRunNo(), tenantId, materials.size(), demandCount, supplyCount,
                    plannedCount, prCount, shortages));
            log.info("[MRP] 运行完成: runNo={}, 物料={}, 需求={}, 计划订单={}, PR={}",
                    header.getRunNo(), materials.size(), demandCount, plannedCount, prCount);
            return header.getRunNo();
        } catch (BusinessException e) {
            header.setStatus("FAILED");
            header.setErrorMessage(e.getMessage());
            header.setFinishedAt(java.time.LocalDateTime.now());
            runHeaderRepository.save(header);
            throw e;
        }
    }

    /**
     * 幂等重跑:前次 OPEN 计划订单作废
     */
    private void cancelPreviousOpenPlannedOrders(Long tenantId) {
        List<MrpPlannedOrder> openOrders = plannedOrderRepository
                .findByTenantIdAndStatusAndIsDeletedFalse(tenantId, "OPEN");
        for (MrpPlannedOrder order : openOrders) {
            order.setStatus("CANCELLED");
            order.setRemark("重跑作废");
            plannedOrderRepository.save(order);
        }
        if (!openOrders.isEmpty()) {
            log.info("[MRP] 幂等清理: 作废 {} 张前次 OPEN 计划订单", openOrders.size());
        }
    }

    /**
     * 装配单物料净需求输入(库存+在途+预留扣减)
     */
    private MaterialNettingInput buildNettingInput(Long tenantId, MmMaterialPlant mp) {
        // 库存:跨库位聚合非限制库存
        BigDecimal stockQty = stockRepository.findByMaterialIdAndTenantId(mp.getMaterialId(), tenantId).stream()
                .filter(s -> mp.getPlantId().equals(s.getPlantId()))
                .map(MmStock::getUnrestrictedStock)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 在途:已审批 PO 开放数量(quantity - quantityDelivered)
        BigDecimal poOpen = BigDecimal.ZERO;
        for (MmPurchaseOrderItm itm : purchaseOrderItmRepository
                .findByMaterialIdAndPlantIdAndTenantId(mp.getMaterialId(), mp.getPlantId(), tenantId)) {
            MmPurchaseOrderHdr hdr = purchaseOrderHdrRepository.findById(itm.getPoHdrId()).orElse(null);
            if (hdr != null && "2".equals(hdr.getStatus()) && !Boolean.TRUE.equals(hdr.getIsDeleted())) {
                BigDecimal delivered = itm.getQuantityDelivered() != null ? itm.getQuantityDelivered() : BigDecimal.ZERO;
                BigDecimal open = itm.getQuantity().subtract(delivered);
                if (open.compareTo(BigDecimal.ZERO) > 0) {
                    poOpen = poOpen.add(open);
                }
            }
        }

        // PR 在途:申请未转 PO 的行数量(行状态未到"4已转PO"即计入,简化语义)
        BigDecimal prOpen = BigDecimal.ZERO;
        for (MmPurchaseReqItm itm : purchaseReqItmRepository
                .findByMaterialIdAndPlantIdAndTenantId(mp.getMaterialId(), mp.getPlantId(), tenantId)) {
            if (!"4".equals(itm.getStatus())) {
                prOpen = prOpen.add(itm.getQuantity());
            }
        }

        // 预留占用:OPEN + PARTIALLY_ISSUED 未领用量
        BigDecimal reserved = reservationRepository
                .findByTenantIdAndMaterialIdAndPlantIdAndStatusAndIsDeletedFalse(tenantId, mp.getMaterialId(), mp.getPlantId(), "OPEN")
                .stream().map(r -> r.getQuantity().subtract(r.getWithdrawnQty() != null ? r.getWithdrawnQty() : BigDecimal.ZERO))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 供给:库存(STOCK) + PO 在途(PO_OPEN) + PR 在途(PR_OPEN)
        List<MaterialNettingInput.SupplyEntry> supplies = new ArrayList<>();
        if (stockQty.add(poOpen).add(prOpen).compareTo(BigDecimal.ZERO) > 0) {
            supplies.add(MaterialNettingInput.SupplyEntry.builder()
                    .supplyType("STOCK")
                    .quantity(stockQty)
                    .availableDate(LocalDate.now())
                    .build());
        }
        if (poOpen.compareTo(BigDecimal.ZERO) > 0) {
            supplies.add(MaterialNettingInput.SupplyEntry.builder()
                    .supplyType("PO_OPEN")
                    .quantity(poOpen)
                    .availableDate(LocalDate.now().plusDays(mp.getPlannedDelivTime() != null ? mp.getPlannedDelivTime() : 0))
                    .build());
        }
        if (prOpen.compareTo(BigDecimal.ZERO) > 0) {
            supplies.add(MaterialNettingInput.SupplyEntry.builder()
                    .supplyType("PR_OPEN")
                    .quantity(prOpen)
                    .availableDate(LocalDate.now())
                    .build());
        }

        // 需求:预留(作为需求参与覆盖——SAP 语义预留即需求)+安全库存
        List<MaterialNettingInput.DemandEntry> demands = new ArrayList<>();
        if (reserved.compareTo(BigDecimal.ZERO) > 0) {
            demands.add(MaterialNettingInput.DemandEntry.builder()
                    .demandType("RESERVATION")
                    .quantity(reserved)
                    .requiredDate(LocalDate.now())
                    .build());
        }
        if (mp.getSafetyStock() != null && mp.getSafetyStock().compareTo(BigDecimal.ZERO) > 0) {
            demands.add(MaterialNettingInput.DemandEntry.builder()
                    .demandType("SAFETY_STOCK")
                    .quantity(mp.getSafetyStock())
                    .requiredDate(LocalDate.now())
                    .build());
        }

        return MaterialNettingInput.builder()
                .tenantId(tenantId)
                .materialId(mp.getMaterialId())
                .plantId(mp.getPlantId())
                .lotSizeProcedure(mp.getLotSizeProcedure())
                .minLotSize(mp.getMinLotSize())
                .maxLotSize(mp.getMaxLotSize())
                .safetyStock(mp.getSafetyStock())
                .reorderPoint(mp.getReorderPoint())
                .plannedDelivTime(mp.getPlannedDelivTime())
                .procurementType(mp.getProcurementType())
                .supplies(supplies)
                .demands(demands)
                .build();
    }

    /**
     * 缺口转采购申请(E 类物料)
     */
    private Long convertToPurchaseReq(Long tenantId, MmMaterialPlant mp, ReceiptProposal proposal, String runNo) {
        com.nexterp.business.supply.dto.CreatePurchaseReqRequest request =
                new com.nexterp.business.supply.dto.CreatePurchaseReqRequest();
        request.setTenantId(tenantId);
        request.setPrType("MRP");
        request.setPlantId(mp.getPlantId());
        request.setDocumentDate(LocalDate.now());
        request.setDeliveryDate(proposal.getFinishDate());
        request.setHeaderText("MRP 自动生成: runNo=" + runNo);

        com.nexterp.business.supply.dto.CreatePurchaseReqRequest.CreatePurchaseReqItemRequest item =
                new com.nexterp.business.supply.dto.CreatePurchaseReqRequest.CreatePurchaseReqItemRequest();
        item.setPrItem(10);
        item.setMaterialId(mp.getMaterialId());
        item.setQuantity(proposal.getQuantity());
        item.setDeliveryDate(proposal.getFinishDate());
        item.setPlantId(mp.getPlantId());
        item.setItemCategory("L");
        request.setItems(List.of(item));

        return purchaseReqService.createPurchaseReq(request);
    }

    private void persistDemands(Long runHeaderId, MaterialNettingInput input) {
        for (MaterialNettingInput.DemandEntry d : input.getDemands()) {
            demandRecordRepository.save(MrpDemandRecord.builder()
                    .runHeaderId(runHeaderId)
                    .materialId(input.getMaterialId())
                    .materialCode(input.getMaterialCode())
                    .plantId(input.getPlantId())
                    .demandType(d.getDemandType())
                    .quantity(d.getQuantity())
                    .requiredDate(d.getRequiredDate())
                    .refType(d.getRefType())
                    .refId(d.getRefId())
                    .status("OPEN")
                    .tenantId(input.getTenantId())
                    .build());
        }
    }

    private void persistSupplies(Long runHeaderId, MaterialNettingInput input) {
        for (MaterialNettingInput.SupplyEntry s : input.getSupplies()) {
            supplyRecordRepository.save(MrpSupplyRecord.builder()
                    .runHeaderId(runHeaderId)
                    .materialId(input.getMaterialId())
                    .materialCode(input.getMaterialCode())
                    .plantId(input.getPlantId())
                    .supplyType(s.getSupplyType())
                    .quantity(s.getQuantity())
                    .availableDate(s.getAvailableDate())
                    .refType(s.getRefType())
                    .refId(s.getRefId())
                    .status("OPEN")
                    .tenantId(input.getTenantId())
                    .build());
        }
    }

    private List<MmMaterialPlant> loadMrpMaterials(Long tenantId, List<Long> plantIds, List<String> mrpControllers) {
        return materialPlantRepository.findByTenantIdAndIsDeletedFalse(tenantId).stream()
                .filter(mp -> mp.getMrpType() != null && !mp.getMrpType().isBlank())
                .filter(mp -> plantIds == null || plantIds.isEmpty() || plantIds.contains(mp.getPlantId()))
                .filter(mp -> mrpControllers == null || mrpControllers.isEmpty()
                        || mrpControllers.contains(mp.getMrpController()))
                .toList();
    }

    private LocalDate earliestProposalDate(List<ReceiptProposal> proposals) {
        return proposals.stream()
                .map(ReceiptProposal::getFinishDate)
                .min(LocalDate::compareTo)
                .orElse(LocalDate.now());
    }

    private String generateRunNo() {
        return "MRP" + java.time.LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }

    private String buildScopeJson(List<Long> plantIds, List<String> mrpControllers) {
        return "{\"plantIds\":" + (plantIds == null ? "[]" : plantIds)
                + ",\"mrpControllers\":" + (mrpControllers == null ? "[]" : mrpControllers) + "}";
    }
}
