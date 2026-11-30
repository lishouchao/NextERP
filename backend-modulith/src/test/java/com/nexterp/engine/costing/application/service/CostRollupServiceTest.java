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
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * 成本滚算执行器测试 (E2)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class CostRollupServiceTest {

    @Mock
    private ProductionBomFacade productionBomFacade;

    @Mock
    private SupplyPriceFacade supplyPriceFacade;

    @Mock
    private CostRollupRunRepository rollupRunRepository;

    @Mock
    private CostRollupItemRepository rollupItemRepository;

    @InjectMocks
    private CostRollupService costRollupService;

    @Test
    @DisplayName("滚算 - 三层归集精确数值(材料/人工/制费)")
    void testRollup_ThreeLayers() {
        // BOM:2×M100(标准价 50)
        when(productionBomFacade.explodeBom(any(), any(), any(), any(), any()))
                .thenReturn(List.of(BomNode.builder()
                        .materialId(100L).materialCode("M100")
                        .cumulativeQty(new BigDecimal("2")).build()));
        when(supplyPriceFacade.getPrice(100L, 1L)).thenReturn(PriceInfo.builder()
                .materialId(100L).priceControl("S")
                .standardPrice(new BigDecimal("50")).currency("CNY").build());

        // 工艺:1 工序,人时 60 分(=1 小时)×费率 30,机时 60 分×费率 40,
        // 变动制费率 10/小时,固定制费率 20/小时
        when(productionBomFacade.getRoutingActivities(any(), any()))
                .thenReturn(List.of(RoutingActivityInfo.builder()
                        .sequenceNo(10)
                        .standardManHours(new BigDecimal("60"))
                        .standardMachineHours(new BigDecimal("60"))
                        .laborRate(new BigDecimal("30"))
                        .machineRate(new BigDecimal("40"))
                        .variableOverheadRate(new BigDecimal("10"))
                        .fixedOverheadRate(new BigDecimal("20"))
                        .build()));

        when(rollupRunRepository.save(any(CostRollupRun.class))).thenAnswer(inv -> {
            CostRollupRun run = inv.getArgument(0);
            run.setId(1L);
            return run;
        });

        CostRollupRun run = costRollupService.rollup(1L, 999L, "P999", "1000",
                BigDecimal.ONE, LocalDate.now(), "PP01");

        // 材料 = 2×50 = 100
        assertEquals(0, run.getMaterialCost().compareTo(new BigDecimal("100")));
        // 人工 = 1 小时×30 = 30
        assertEquals(0, run.getLaborCost().compareTo(new BigDecimal("30")));
        // 制费 = 机 40 + 变动 10 + 固定 20 = 70
        assertEquals(0, run.getOverheadCost().compareTo(new BigDecimal("70")));
        // 合计 200,单位成本 200
        assertEquals(0, run.getTotalCost().compareTo(new BigDecimal("200")));
        assertEquals(0, run.getUnitCost().compareTo(new BigDecimal("200")));

        // 快照行:材料 1 行 + 人工 1 行 + 机器 1 行 + 制费 1 行 = 4 行
        ArgumentCaptor<CostRollupItem> captor = ArgumentCaptor.forClass(CostRollupItem.class);
        verify(rollupItemRepository, org.mockito.Mockito.times(4)).save(captor.capture());
        List<CostRollupItem> items = captor.getAllValues();
        // 制货行含固定/可变拆分
        CostRollupItem overhead = items.stream()
                .filter(i -> "OVERHEAD".equals(i.getSourceType())).findFirst().orElseThrow();
        assertEquals(0, overhead.getFixedCost().compareTo(new BigDecimal("20")));
        assertEquals(0, overhead.getVariableCost().compareTo(new BigDecimal("10")));
    }

    @Test
    @DisplayName("滚算 - 无 BOM 无工艺(纯人工零成本)")
    void testRollup_EmptyInputs() {
        when(productionBomFacade.explodeBom(any(), any(), any(), any(), any()))
                .thenReturn(List.of());
        when(productionBomFacade.getRoutingActivities(any(), any()))
                .thenReturn(List.of());
        when(rollupRunRepository.save(any(CostRollupRun.class))).thenAnswer(inv -> {
            CostRollupRun run = inv.getArgument(0);
            run.setId(2L);
            return run;
        });

        CostRollupRun run = costRollupService.rollup(1L, 999L, "P999", "1000",
                new BigDecimal("10"), LocalDate.now(), "PP01");

        assertEquals(0, run.getTotalCost().compareTo(BigDecimal.ZERO));
        // 无组件无工序 → 零快照行
        verify(rollupItemRepository, org.mockito.Mockito.never()).save(any());
    }
}
