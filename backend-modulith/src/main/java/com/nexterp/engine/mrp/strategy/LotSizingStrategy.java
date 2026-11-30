package com.nexterp.engine.mrp.strategy;

import com.nexterp.engine.mrp.dto.MaterialNettingInput;
import com.nexterp.engine.mrp.dto.ReceiptProposal;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 批量策略 SPI —— 新策略 = 新 @Component 实现,零改码注册
 *
 * @author NextERP
 */
public interface LotSizingStrategy {

    /**
     * 是否支持该策略编码 (MmMaterialPlant.lotSizeProcedure)
     */
    boolean supports(String lotSizeProcedure);

    /**
     * 由净需求量产出补货建议
     *
     * @param netRequirement 净需求量 (含安全库存缺口)
     * @param earliestDate   最早未覆盖需求日
     * @param input          物料参数快照
     */
    List<ReceiptProposal> calculate(BigDecimal netRequirement, LocalDate earliestDate,
                                    MaterialNettingInput input);
}
