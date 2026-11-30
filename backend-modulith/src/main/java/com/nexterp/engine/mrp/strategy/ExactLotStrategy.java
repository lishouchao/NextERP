package com.nexterp.engine.mrp.strategy;

import com.nexterp.engine.mrp.dto.MaterialNettingInput;
import com.nexterp.engine.mrp.dto.ReceiptProposal;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 逐批策略 (EXACT):净需求即补货量,SAP EX 对标
 *
 * @author NextERP
 */
@Component
public class ExactLotStrategy implements LotSizingStrategy {

    @Override
    public boolean supports(String lotSizeProcedure) {
        return "EX".equalsIgnoreCase(lotSizeProcedure) || "EXACT".equalsIgnoreCase(lotSizeProcedure);
    }

    @Override
    public List<ReceiptProposal> calculate(BigDecimal netRequirement, LocalDate earliestDate,
                                           MaterialNettingInput input) {
        if (netRequirement.compareTo(BigDecimal.ZERO) <= 0) {
            return List.of();
        }
        return List.of(ReceiptProposal.builder()
                .quantity(netRequirement)
                .finishDate(earliestDate)
                .startDate(backwardSchedule(earliestDate, input.getPlannedDelivTime()))
                .lotSizeStrategy("EX")
                .build());
    }

    static LocalDate backwardSchedule(LocalDate finishDate, Integer leadTimeDays) {
        if (leadTimeDays == null || leadTimeDays <= 0) {
            return finishDate;
        }
        return finishDate.minusDays(leadTimeDays);
    }
}
