package com.nexterp.business.production.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * BOM 展开节点
 *
 * @author NextERP
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BomNode {

    private Long materialId;

    private String materialCode;

    private Long level;

    /**
     * 累计数量 (逐层复合废品放大后)
     */
    private BigDecimal cumulativeQty;

    private Long bomId;

    private Long bomDetailId;

    private BigDecimal scrapRate;

    private Boolean keyComponent;
}
