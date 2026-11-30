package com.nexterp.engine.mrp.strategy;

import com.nexterp.engine.mrp.dto.MaterialNettingInput;
import com.nexterp.engine.mrp.dto.ReceiptProposal;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 再订货点策略 (REORDER_POINT):低于再订货点即补至最大库存,SAP VB 对标
 *
 * @author NextERP
 */
@Component
public class ReorderPointLotStrategy implements LotSizingStrategy {

    @Override
    public boolean supports(String lotSizeProcedure) {
        return "VB".equalsIgnoreCase(lotSizeProcedure) || "REORDER_POINT".equalsIgnoreCase(lotSizeProcedure);
    }

    @Override
    public List<ReceiptProposal> calculate(BigDecimal netRequirement, LocalDate earliestDate,
                                           MaterialNettingInput input) {
        if (netRequirement.compareTo(BigDecimal.ZERO) <= 0) {
            return List.of();
        }
        // 补至最大库存;无最大库存配置则按净需求(行为退化为 EX)
        BigDecimal qty = netRequirement;
        if (input.getMaxLotSize() != null && input.getMaxLotSize().compareTo(BigDecimal.ZERO) > 0
                && qty.compareTo(input.getMaxLotSize()) < 0) {
            qty = input.getMaxLotSize();
        }
        return List.of(ReceiptProposal.builder()
                .quantity(qty)
                .finishDate(earliestDate)
                .startDate(ExactLotStrategy.backwardSchedule(earliestDate, input.getPlannedDelivTime()))
                .lotSizeStrategy("VB")
                .build());
    }
}
