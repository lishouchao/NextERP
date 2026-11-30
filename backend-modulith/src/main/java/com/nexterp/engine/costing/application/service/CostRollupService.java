package com.nexterp.engine.costing.application.service;

import com.nexterp.business.production.ProductionBomFacade;
import com.nexterp.business.production.dto.BomNode;
import com.nexterp.business.supply.SupplyPriceFacade;
import com.nexterp.engine.costing.domain.model.CostRollupItem;
import com.nexterp.engine.costing.domain.model.CostRollupRun;
import com.nexterp.engine.costing.domain.repository.CostRollupItemRepository;
import com.nexterp.engine.costing.domain.repository.CostRollupRunRepository;
import com.nexterp.engine.costing.dto.PriceInfo;
import com.nexterp.engine.costing.dto.RoutingActivityInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 成本滚算执行器 —— 三层滚算(材料/工时/归集),CKIS 形态快照
 * 材料层:BOM 展开 × 物料价;工时层:工艺工时 × 四费率;归集层:固定/可变到成本类别
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CostRollupService {

    private static final BigDecimal MINUTES_PER_HOUR = new BigDecimal("60");

    private final ProductionBomFacade productionBomFacade;
    private final SupplyPriceFacade supplyPriceFacade;
    private final CostRollupRunRepository rollupRunRepository;
    private final CostRollupItemRepository rollupItemRepository;

    /**
     * 执行成本滚算并落快照
     */
    @Transactional(rollbackFor = Exception.class)
    public CostRollupRun rollup(Long tenantId, Long materialId, String materialCode, String plantCode,
                                BigDecimal quantity, LocalDate costDate, String costVersion) {
        // ── 材料层:BOM 展开 × 物料价 ──
        List<BomNode> bomNodes = productionBomFacade.explodeBom(
                materialId, quantity, costDate, tenantId, null);
        BigDecimal materialTotal = BigDecimal.ZERO;
        List<CostRollupItem> items = new ArrayList<>();

        for (BomNode node : bomNodes) {
            PriceInfo price = supplyPriceFacade.getPrice(node.getMaterialId(), tenantId);
            BigDecimal cost = node.getCumulativeQty().multiply(price.getEffectivePrice())
                    .setScale(2, RoundingMode.HALF_UP);
            materialTotal = materialTotal.add(cost);
            items.add(CostRollupItem.builder()
                    .costCategory("01")
                    .sourceType("MATERIAL")
                    .sourceRef(node.getMaterialCode() != null ? node.getMaterialCode()
                            : String.valueOf(node.getMaterialId()))
                    .variableCost(cost)
                    .fixedCost(BigDecimal.ZERO)
                    .totalCost(cost)
                    .tenantId(tenantId)
                    .build());
        }

        // ── 工时层:工艺工时 × 四费率 ──
        List<RoutingActivityInfo> activities = productionBomFacade.getRoutingActivities(materialId, tenantId);
        BigDecimal laborTotal = BigDecimal.ZERO;
        BigDecimal machineTotal = BigDecimal.ZERO;
        BigDecimal variableOverheadTotal = BigDecimal.ZERO;
        BigDecimal fixedOverheadTotal = BigDecimal.ZERO;

        for (RoutingActivityInfo activity : activities) {
            BigDecimal manHours = hours(activity.getStandardManHours());
            BigDecimal machineHours = hours(activity.getStandardMachineHours());

            BigDecimal labor = manHours.multiply(nvl(activity.getLaborRate()));
            BigDecimal machine = machineHours.multiply(nvl(activity.getMachineRate()));
            BigDecimal varOh = machineHours.multiply(nvl(activity.getVariableOverheadRate()));
            BigDecimal fixOh = machineHours.multiply(nvl(activity.getFixedOverheadRate()));

            laborTotal = laborTotal.add(labor);
            machineTotal = machineTotal.add(machine);
            variableOverheadTotal = variableOverheadTotal.add(varOh);
            fixedOverheadTotal = fixedOverheadTotal.add(fixOh);

            items.add(CostRollupItem.builder()
                    .costCategory("02")
                    .sourceType("LABOR")
                    .sourceRef("工序" + activity.getSequenceNo())
                    .variableCost(labor)
                    .fixedCost(BigDecimal.ZERO)
                    .totalCost(labor)
                    .tenantId(tenantId)
                    .build());
            items.add(CostRollupItem.builder()
                    .costCategory("03")
                    .sourceType("MACHINE")
                    .sourceRef("工序" + activity.getSequenceNo())
                    .variableCost(machine)
                    .fixedCost(BigDecimal.ZERO)
                    .totalCost(machine)
                    .tenantId(tenantId)
                    .build());
            items.add(CostRollupItem.builder()
                    .costCategory("03")
                    .sourceType("OVERHEAD")
                    .sourceRef("工序" + activity.getSequenceNo())
                    .variableCost(varOh)
                    .fixedCost(fixOh)
                    .totalCost(varOh.add(fixOh))
                    .tenantId(tenantId)
                    .build());
        }

        // ── 归集层 ──
        BigDecimal overheadTotal = machineTotal.add(variableOverheadTotal).add(fixedOverheadTotal);
        BigDecimal totalCost = materialTotal.add(laborTotal).add(overheadTotal);
        BigDecimal unitCost = quantity.compareTo(BigDecimal.ZERO) > 0
                ? totalCost.divide(quantity, 4, RoundingMode.HALF_UP) : BigDecimal.ZERO;

        CostRollupRun run = CostRollupRun.builder()
                .materialId(materialId)
                .materialCode(materialCode)
                .plantCode(plantCode)
                .quantity(quantity)
                .costDate(costDate)
                .costVersion(costVersion)
                .materialCost(materialTotal)
                .laborCost(laborTotal)
                .overheadCost(overheadTotal)
                .totalCost(totalCost)
                .unitCost(unitCost)
                .currency("CNY")
                .tenantId(tenantId)
                .build();
        run = rollupRunRepository.save(run);

        for (CostRollupItem item : items) {
            item.setRollupRunId(run.getId());
            rollupItemRepository.save(item);
        }

        log.info("[成本滚算] material={}, qty={}, 材料={}, 人工={}, 制费={}, 单位成本={}",
                materialCode, quantity, materialTotal, laborTotal, overheadTotal, unitCost);
        return run;
    }

    private BigDecimal hours(BigDecimal minutes) {
        if (minutes == null) {
            return BigDecimal.ZERO;
        }
        return minutes.divide(MINUTES_PER_HOUR, 4, RoundingMode.HALF_UP);
    }

    private BigDecimal nvl(BigDecimal value) {
        return value != null ? value : BigDecimal.ZERO;
    }
}
