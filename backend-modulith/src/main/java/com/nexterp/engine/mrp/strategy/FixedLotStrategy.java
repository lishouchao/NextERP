package com.nexterp.engine.mrp.strategy;

import com.nexterp.engine.mrp.dto.MaterialNettingInput;
import com.nexterp.engine.mrp.dto.ReceiptProposal;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 固定批量策略 (FIXED):按固定批量拆分补货,SAP FS 对标
 *
 * @author NextERP
 */
@Component
public class FixedLotStrategy implements LotSizingStrategy {

    @Override
    public boolean supports(String lotSizeProcedure) {
        return "FS".equalsIgnoreCase(lotSizeProcedure) || "FIXED".equalsIgnoreCase(lotSizeProcedure);
    }

    @Override
    public List<ReceiptProposal> calculate(BigDecimal netRequirement, LocalDate earliestDate,
                                           MaterialNettingInput input) {
        if (netRequirement.compareTo(BigDecimal.ZERO) <= 0) {
            return List.of();
        }
        BigDecimal fixed = input.getFixedLotSize();
        if (fixed == null || fixed.compareTo(BigDecimal.ZERO) <= 0) {
            fixed = input.getMinLotSize();
        }
        if (fixed == null || fixed.compareTo(BigDecimal.ZERO) <= 0) {
            return List.of(ReceiptProposal.builder()
                    .quantity(netRequirement)
                    .finishDate(earliestDate)
                    .startDate(ExactLotStrategy.backwardSchedule(earliestDate, input.getPlannedDelivTime()))
                    .lotSizeStrategy("FS")
                    .build());
        }

        List<ReceiptProposal> proposals = new ArrayList<>();
        BigDecimal remaining = netRequirement;
        LocalDate date = earliestDate;
        while (remaining.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal qty = remaining.min(fixed);
            proposals.add(ReceiptProposal.builder()
                    .quantity(qty)
                    .finishDate(date)
                    .startDate(ExactLotStrategy.backwardSchedule(date, input.getPlannedDelivTime()))
                    .lotSizeStrategy("FS")
                    .build());
            remaining = remaining.subtract(qty);
        }
        return proposals;
    }
}
