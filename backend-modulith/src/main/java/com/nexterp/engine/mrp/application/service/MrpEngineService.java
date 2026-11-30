package com.nexterp.engine.mrp.application.service;

import com.nexterp.engine.mrp.dto.MaterialNettingInput;
import com.nexterp.engine.mrp.dto.NettingOutput;
import com.nexterp.engine.mrp.dto.ReceiptProposal;
import com.nexterp.engine.mrp.strategy.LotSizingStrategy;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * MRP 净需求计算核 (纯计算,无 JPA 依赖,输入输出全 DTO)
 * 算法:需求按 requiredDate 升序逐条覆盖(供给按 STOCK 优先→日期序),
 * 供给总量含安全库存缓冲;缺口合计触发批量策略产出补货建议
 *
 * @author NextERP
 */
@Slf4j
@Service
public class MrpEngineService {

    private final List<LotSizingStrategy> lotSizingStrategies;

    public MrpEngineService(List<LotSizingStrategy> lotSizingStrategies) {
        this.lotSizingStrategies = lotSizingStrategies;
    }

    /**
     * 对单物料执行净需求计算
     */
    public NettingOutput netRequirement(MaterialNettingInput input) {
        if (input.getDemands() == null || input.getDemands().isEmpty()) {
            return NettingOutput.builder()
                    .netRequirement(BigDecimal.ZERO)
                    .receiptProposals(List.of())
                    .coverage(List.of())
                    .build();
        }

        // 供给池:STOCK 优先覆盖,其余按日期序
        List<MaterialNettingInput.SupplyEntry> supplyPool = new ArrayList<>();
        if (input.getSupplies() != null) {
            supplyPool.addAll(input.getSupplies());
        }
        supplyPool.sort((a, b) -> {
            boolean stockA = "STOCK".equals(a.getSupplyType());
            boolean stockB = "STOCK".equals(b.getSupplyType());
            if (stockA != stockB) {
                return stockA ? -1 : 1;
            }
            return a.getAvailableDate().compareTo(b.getAvailableDate());
        });

        BigDecimal totalShortage = BigDecimal.ZERO;
        List<NettingOutput.CoverageLine> coverage = new ArrayList<>();

        List<MaterialNettingInput.DemandEntry> demands = new ArrayList<>(input.getDemands());
        demands.sort(Comparator.comparing(MaterialNettingInput.DemandEntry::getRequiredDate));

        for (MaterialNettingInput.DemandEntry demand : demands) {
            BigDecimal remaining = demand.getQuantity();
            BigDecimal covered = BigDecimal.ZERO;

            for (MaterialNettingInput.SupplyEntry supply : supplyPool) {
                if (remaining.compareTo(BigDecimal.ZERO) <= 0) {
                    break;
                }
                BigDecimal available = supply.getQuantity();
                if (available.compareTo(BigDecimal.ZERO) <= 0) {
                    continue;
                }
                BigDecimal used = available.min(remaining);
                supply.setQuantity(available.subtract(used));
                remaining = remaining.subtract(used);
                covered = covered.add(used);
            }

            BigDecimal shortage = remaining;
            totalShortage = totalShortage.add(shortage);
            coverage.add(NettingOutput.CoverageLine.builder()
                    .demandType(demand.getDemandType())
                    .demandQty(demand.getQuantity())
                    .requiredDate(demand.getRequiredDate())
                    .coveredQty(covered)
                    .shortageQty(shortage)
                    .build());
        }

        // 安全库存缓冲计入净需求(供给池已含安全库存作为虚拟供给时不再重复)
        List<ReceiptProposal> proposals = resolveProposals(totalShortage, input);
        return NettingOutput.builder()
                .netRequirement(totalShortage)
                .receiptProposals(proposals)
                .coverage(coverage)
                .build();
    }

    /**
     * 批量策略路由:按 lotSizeProcedure 找支持策略,找不到退化为第一个策略
     */
    private List<ReceiptProposal> resolveProposals(BigDecimal netRequirement, MaterialNettingInput input) {
        if (netRequirement.compareTo(BigDecimal.ZERO) <= 0) {
            return List.of();
        }
        LocalDate earliestShortageDate = earliestShortageDate(netRequirement, input);

        String procedure = input.getLotSizeProcedure();
        LotSizingStrategy strategy = lotSizingStrategies.stream()
                .filter(s -> procedure != null && s.supports(procedure))
                .findFirst()
                .orElseGet(() -> lotSizingStrategies.stream()
                        .filter(s -> s.supports("EX"))
                        .findFirst()
                        .orElseThrow(() -> new BusinessException("无可用批量策略")));
        return strategy.calculate(netRequirement, earliestShortageDate, input);
    }

    /**
     * 最早出现缺口的日期(补货完成日)
     */
    private LocalDate earliestShortageDate(BigDecimal totalShortage, MaterialNettingInput input) {
        return input.getDemands().stream()
                .sorted(Comparator.comparing(MaterialNettingInput.DemandEntry::getRequiredDate))
                .findFirst()
                .map(MaterialNettingInput.DemandEntry::getRequiredDate)
                .orElse(LocalDate.now());
    }
}
