package com.nexterp.engine.mrp.strategy;

import com.nexterp.engine.mrp.dto.MaterialNettingInput;
import com.nexterp.engine.mrp.dto.ReceiptProposal;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 最小/最大批量策略 (MIN_MAX):按最小批量向上取整、封顶最大批量,SAP FX 简化对标
 *
 * @author NextERP
 */
@Component
public class MinMaxLotStrategy implements LotSizingStrategy {

    @Override
    public boolean supports(String lotSizeProcedure) {
        return "FX".equalsIgnoreCase(lotSizeProcedure) || "MIN_MAX".equalsIgnoreCase(lotSizeProcedure);
    }

    @Override
    public List<ReceiptProposal> calculate(BigDecimal netRequirement, LocalDate earliestDate,
                                           MaterialNettingInput input) {
        if (netRequirement.compareTo(BigDecimal.ZERO) <= 0) {
            return List.of();
        }
        BigDecimal qty = netRequirement;
        if (input.getMinLotSize() != null && qty.compareTo(input.getMinLotSize()) < 0) {
            qty = input.getMinLotSize();
        }
        if (input.getMaxLotSize() != null && qty.compareTo(input.getMaxLotSize()) > 0) {
            qty = input.getMaxLotSize();
        }
        return List.of(ReceiptProposal.builder()
                .quantity(qty)
                .finishDate(earliestDate)
                .startDate(ExactLotStrategy.backwardSchedule(earliestDate, input.getPlannedDelivTime()))
                .lotSizeStrategy("FX")
                .build());
    }
}
