package com.nexterp.business.supply;

import com.nexterp.business.supply.domain.model.MmMaterialValuation;
import com.nexterp.business.supply.domain.repository.MmMaterialValuationRepository;
import com.nexterp.engine.costing.dto.PriceInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 供应链 Facade —— engine/costing 访问物料价格评估的唯一入口
 *
 * @author NextERP
 */
@Component
@RequiredArgsConstructor
public class SupplyPriceFacade {

    public static final String DEFAULT_VALUATION_AREA = "0000";

    private final MmMaterialValuationRepository materialValuationRepository;

    /**
     * 取物料价格 (priceControl=S 取标准价,否则移动平均价)
     */
    public PriceInfo getPrice(Long materialId, Long tenantId) {
        return materialValuationRepository
                .findByMaterialIdAndValuationAreaAndIsDeletedFalse(materialId, DEFAULT_VALUATION_AREA)
                .map(this::toPriceInfo)
                .orElse(PriceInfo.builder()
                        .materialId(materialId)
                        .priceControl("V")
                        .standardPrice(null)
                        .movingPrice(java.math.BigDecimal.ZERO)
                        .currency("CNY")
                        .build());
    }

    private PriceInfo toPriceInfo(MmMaterialValuation valuation) {
        return PriceInfo.builder()
                .materialId(valuation.getMaterialId())
                .priceControl(valuation.getPriceControl())
                .standardPrice(valuation.getStandardPrice())
                .movingPrice(valuation.getMovingPrice())
                .currency(valuation.getCurrency())
                .build();
    }
}
