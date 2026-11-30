package com.nexterp.engine.mrp.application.service;

import com.nexterp.engine.mrp.dto.MaterialNettingInput;
import com.nexterp.engine.mrp.dto.NettingOutput;
import com.nexterp.engine.mrp.dto.ReceiptProposal;
import com.nexterp.engine.mrp.strategy.ExactLotStrategy;
import com.nexterp.engine.mrp.strategy.FixedLotStrategy;
import com.nexterp.engine.mrp.strategy.MinMaxLotStrategy;
import com.nexterp.engine.mrp.strategy.ReorderPointLotStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * MRP 净需求引擎测试 (E2)
 *
 * @author NextERP
 */
class MrpEngineServiceTest {

    private MrpEngineService engineService;

    @BeforeEach
    void setUp() {
        engineService = new MrpEngineService(List.of(
                new ExactLotStrategy(),
                new MinMaxLotStrategy(),
                new FixedLotStrategy(),
                new ReorderPointLotStrategy()));
    }

    private MaterialNettingInput.MaterialNettingInputBuilder baseInput() {
        return MaterialNettingInput.builder()
                .tenantId(1L)
                .materialId(100L)
                .plantId(10L)
                .lotSizeProcedure("EX")
                .plannedDelivTime(7)
                .procurementType("E");
    }

    @Test
    @DisplayName("净需求 - 供给充足无缺口")
    void testNetRequirement_FullyCovered() {
        MaterialNettingInput input = baseInput()
                .supplies(List.of(supply("STOCK", "100", LocalDate.now())))
                .demands(List.of(demand("RESERVATION", "60", LocalDate.now())))
                .build();

        NettingOutput output = engineService.netRequirement(input);

        assertEquals(0, output.getNetRequirement().compareTo(BigDecimal.ZERO));
        assertTrue(output.getReceiptProposals().isEmpty());
    }

    @Test
    @DisplayName("净需求 - 缺口触发补货(EX 策略,数量=缺口)")
    void testNetRequirement_ShortageTriggersProposal() {
        MaterialNettingInput input = baseInput()
                .supplies(List.of(supply("STOCK", "30", LocalDate.now())))
                .demands(List.of(demand("RESERVATION", "60", LocalDate.now()),
                        demand("SAFETY_STOCK", "20", LocalDate.now())))
                .build();

        NettingOutput output = engineService.netRequirement(input);

        // 缺口 = 60+20-30 = 50
        assertEquals(0, output.getNetRequirement().compareTo(new BigDecimal("50")));
        assertEquals(1, output.getReceiptProposals().size());
        assertEquals(0, output.getReceiptProposals().get(0).getQuantity().compareTo(new BigDecimal("50")));
    }

    @Test
    @DisplayName("净需求 - 供给按日期序覆盖(STOCK 优先)")
    void testNetRequirement_StockFirstThenDatedSupply() {
        MaterialNettingInput input = baseInput()
                .supplies(List.of(
                        supply("PO_OPEN", "40", LocalDate.now().plusDays(10)),
                        supply("STOCK", "30", LocalDate.now())))
                .demands(List.of(demand("RESERVATION", "100", LocalDate.now())))
                .build();

        NettingOutput output = engineService.netRequirement(input);

        // 缺口 = 100-30-40 = 30
        assertEquals(0, output.getNetRequirement().compareTo(new BigDecimal("30")));
        // 覆盖明细:30 覆盖+70 缺口
        assertEquals(0, output.getCoverage().get(0).getCoveredQty().compareTo(new BigDecimal("70")));
    }

    @Test
    @DisplayName("批量策略 - MIN_MAX 下限抬升")
    void testLotSizing_MinMaxFloor() {
        MaterialNettingInput input = baseInput()
                .lotSizeProcedure("FX")
                .minLotSize(new BigDecimal("50"))
                .maxLotSize(new BigDecimal("200"))
                .supplies(List.of())
                .demands(List.of(demand("RESERVATION", "30", LocalDate.now())))
                .build();

        NettingOutput output = engineService.netRequirement(input);

        // 缺口 30 → 抬到 minLotSize 50
        assertEquals(0, output.getReceiptProposals().get(0).getQuantity().compareTo(new BigDecimal("50")));
    }

    @Test
    @DisplayName("批量策略 - FIXED 拆分多批")
    void testLotSizing_FixedSplit() {
        MaterialNettingInput input = baseInput()
                .lotSizeProcedure("FS")
                .fixedLotSize(new BigDecimal("40"))
                .supplies(List.of())
                .demands(List.of(demand("RESERVATION", "100", LocalDate.now())))
                .build();

        NettingOutput output = engineService.netRequirement(input);

        // 100 → 40+40+20 三批
        assertEquals(3, output.getReceiptProposals().size());
        BigDecimal total = output.getReceiptProposals().stream()
                .map(ReceiptProposal::getQuantity).reduce(BigDecimal.ZERO, BigDecimal::add);
        assertEquals(0, total.compareTo(new BigDecimal("100")));
    }

    @Test
    @DisplayName("批量策略 - VB 补至最大库存")
    void testLotSizing_ReorderPointToMax() {
        MaterialNettingInput input = baseInput()
                .lotSizeProcedure("VB")
                .maxLotSize(new BigDecimal("150"))
                .supplies(List.of())
                .demands(List.of(demand("RESERVATION", "80", LocalDate.now())))
                .build();

        NettingOutput output = engineService.netRequirement(input);

        assertEquals(0, output.getReceiptProposals().get(0).getQuantity().compareTo(new BigDecimal("150")));
    }

    @Test
    @DisplayName("提前期倒排 - startDate = finishDate - leadTime")
    void testBackwardScheduling() {
        MaterialNettingInput input = baseInput()
                .plannedDelivTime(7)
                .supplies(List.of())
                .demands(List.of(demand("RESERVATION", "10", LocalDate.of(2026, 12, 15)))
                )
                .build();

        NettingOutput output = engineService.netRequirement(input);

        ReceiptProposal proposal = output.getReceiptProposals().get(0);
        assertEquals(LocalDate.of(2026, 12, 8), proposal.getStartDate());
        assertEquals(LocalDate.of(2026, 12, 15), proposal.getFinishDate());
    }

    private MaterialNettingInput.SupplyEntry supply(String type, String qty, LocalDate date) {
        return MaterialNettingInput.SupplyEntry.builder()
                .supplyType(type).quantity(new BigDecimal(qty)).availableDate(date).build();
    }

    private MaterialNettingInput.DemandEntry demand(String type, String qty, LocalDate date) {
        return MaterialNettingInput.DemandEntry.builder()
                .demandType(type).quantity(new BigDecimal(qty)).requiredDate(date).build();
    }
}
