package com.nexterp.engine.pricing.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 定价请求
 *
 * @author NextERP
 */
@Data
@Builder
public class PricingRequest {

    private Long tenantId;

    /**
     * 定价过程编码 (空 = 默认 RVAA01)
     */
    private String procedureCode;

    private Long customerId;

    private Long materialId;

    private BigDecimal qty;

    private Long salesOrgId;

    private String distributionChannel;

    private LocalDate pricingDate;

    private String currency;
}
