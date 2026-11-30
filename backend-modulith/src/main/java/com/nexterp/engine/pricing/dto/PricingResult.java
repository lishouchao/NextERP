package com.nexterp.engine.pricing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 定价结果 (含快照行,可复算)
 *
 * @author NextERP
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PricingResult {

    private String procedureCode;

    private LocalDate pricingDate;

    private String currency;

    private BigDecimal basePrice;

    private BigDecimal netValue;

    private BigDecimal taxAmount;

    private BigDecimal grossValue;

    /**
     * 定价步骤明细 (与快照行同构)
     */
    private List<PricingStepResult> steps;
}
