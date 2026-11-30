package com.nexterp.engine.mrp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 补货建议 (批量策略产出,编排器据此转采购申请或计划订单)
 *
 * @author NextERP
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReceiptProposal {

    private BigDecimal quantity;

    /**
     * 完成日 (=最早未覆盖需求日)
     */
    private LocalDate finishDate;

    /**
     * 开始日 (完成日 - 提前期)
     */
    private LocalDate startDate;

    private String lotSizeStrategy;
}
