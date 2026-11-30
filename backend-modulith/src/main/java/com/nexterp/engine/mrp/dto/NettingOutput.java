package com.nexterp.engine.mrp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * MRP 净需求计算输出
 *
 * @author NextERP
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NettingOutput {

    /**
     * 净需求量 (缺口合计,0 = 无缺口)
     */
    private BigDecimal netRequirement;

    /**
     * 补货建议 (批量策略产出,一条或多条)
     */
    private List<ReceiptProposal> receiptProposals;

    /**
     * 覆盖明细 (需求→供给的覆盖记录,可解释性)
     */
    private List<CoverageLine> coverage;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CoverageLine {
        private String demandType;
        private BigDecimal demandQty;
        private LocalDate requiredDate;
        private BigDecimal coveredQty;
        private BigDecimal shortageQty;
    }
}
