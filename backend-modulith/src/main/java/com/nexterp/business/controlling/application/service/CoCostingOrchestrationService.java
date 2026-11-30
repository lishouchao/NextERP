package com.nexterp.business.controlling.application.service;

import com.nexterp.business.controlling.domain.model.CoCostComponent;
import com.nexterp.business.controlling.domain.model.CoCostEstimate;
import com.nexterp.business.controlling.event.CostEstimateReleasedEvent;
import com.nexterp.engine.costing.application.service.CostRollupService;
import com.nexterp.engine.costing.domain.model.CostRollupRun;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 成本滚算编排服务 —— 引擎滚算 → CoCostEstimate/CoCostComponent 落库 → 状态链 01→02→04 发布
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CoCostingOrchestrationService {

    private final CostRollupService costRollupService;
    private final CoCostEstimateService costEstimateService;
    private final ApplicationEventPublisher eventPublisher;

    /**
     * 执行滚算并发布成本估算
     *
     * @return estimateNumber
     */
    @Transactional(rollbackFor = Exception.class)
    public String rollupAndRelease(Long tenantId, Long materialId, String materialCode, String plantCode,
                                   BigDecimal quantity, String costVersion) {
        // 1. 引擎滚算(三层,快照落 engine/costing)
        CostRollupRun run = costRollupService.rollup(tenantId, materialId, materialCode, plantCode,
                quantity, LocalDate.now(), costVersion);

        // 2. 落 CoCostEstimate(estimateType 01 标准)
        CoCostEstimate estimate = CoCostEstimate.builder()
                .materialId(materialId)
                .materialCode(materialCode)
                .plantCode(plantCode)
                .estimateType("01")
                .estimateVersion(costVersion)
                .quantity(quantity)
                .materialCost(run.getMaterialCost())
                .laborCost(run.getLaborCost())
                .overheadCost(run.getOverheadCost())
                .totalCost(run.getTotalCost())
                .unitCost(run.getUnitCost())
                .currencyCode(run.getCurrency())
                .validFrom(LocalDate.now())
                .validTo(LocalDate.of(9999, 12, 31))
                .tenantId(tenantId)
                .build();
        Long estimateId = costEstimateService.createCostEstimate(estimate);

        // 3. 成本组件(料/工/费三元)
        costEstimateService.addCostComponent(estimateId, CoCostComponent.builder()
                .lineNo(10).costCategory("01").costElementName("直接材料")
                .variableCost(run.getMaterialCost()).fixedCost(BigDecimal.ZERO)
                .totalCost(run.getMaterialCost()).tenantId(tenantId).build());
        costEstimateService.addCostComponent(estimateId, CoCostComponent.builder()
                .lineNo(20).costCategory("02").costElementName("人工")
                .variableCost(run.getLaborCost()).fixedCost(BigDecimal.ZERO)
                .totalCost(run.getLaborCost()).tenantId(tenantId).build());
        costEstimateService.addCostComponent(estimateId, CoCostComponent.builder()
                .lineNo(30).costCategory("03").costElementName("制造费用")
                .variableCost(run.getOverheadCost()).fixedCost(BigDecimal.ZERO)
                .totalCost(run.getOverheadCost()).tenantId(tenantId).build());

        // 4. 状态链直达发布(02→04)
        costEstimateService.releaseCostEstimate(estimateId);

        // 5. 发布事件(OrgMind 单位成本趋势)
        String estimateNumber = costEstimateService.getCostEstimateById(estimateId).getEstimateNumber();
        eventPublisher.publishEvent(new CostEstimateReleasedEvent(
                estimateNumber, materialId, materialCode, plantCode, quantity,
                run.getUnitCost(), run.getMaterialCost(), run.getLaborCost(),
                run.getOverheadCost(), costVersion, tenantId));

        log.info("[成本滚算] 估算发布: estimateNumber={}, material={}, unitCost={}",
                estimateNumber, materialCode, run.getUnitCost());
        return estimateNumber;
    }
}
