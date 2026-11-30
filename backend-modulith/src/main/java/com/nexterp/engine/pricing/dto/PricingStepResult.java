package com.nexterp.engine.pricing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 定价步骤结果
 *
 * @author NextERP
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PricingStepResult {

    private Integer stepNo;

    private String conditionTypeCode;

    /**
     * 条件值 (KWERT)
     */
    private BigDecimal conditionValue;

    /**
     * 计算基值 (KAWRT)
     */
    private BigDecimal calcBase;

    private BigDecimal rate;

    private Boolean statistical;

    /**
     * 来源条件记录ID (空 = 未命中条件记录,如强制缺失)
     */
    private Long sourceConditionRecordId;
}
