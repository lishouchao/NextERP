package com.nexterp.engine.costing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 物料价格信息 (SupplyPriceFacade 输出)
 *
 * @author NextERP
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PriceInfo {

    private Long materialId;

    /**
     * 价格控制: S-标准价 / V-移动平均价
     */
    private String priceControl;

    private BigDecimal standardPrice;

    private BigDecimal movingPrice;

    private String currency;

    /**
     * 有效单价 (S 取标准价,否则移动平均价)
     */
    public BigDecimal getEffectivePrice() {
        if ("S".equals(priceControl) && standardPrice != null) {
            return standardPrice;
        }
        return movingPrice != null ? movingPrice : BigDecimal.ZERO;
    }
}
