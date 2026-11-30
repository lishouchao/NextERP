package com.nexterp.engine.mrp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * MRP 净需求计算输入 (物料级参数快照 + 供需清单,纯 DTO 无 JPA 依赖)
 *
 * @author NextERP
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialNettingInput {

    private Long tenantId;

    private Long materialId;

    private String materialCode;

    private Long plantId;

    /**
     * 批量策略编码: EXACT / MIN_MAX / FIXED / REORDER_POINT
     */
    private String lotSizeProcedure;

    private BigDecimal minLotSize;

    private BigDecimal maxLotSize;

    private BigDecimal fixedLotSize;

    private BigDecimal safetyStock;

    private BigDecimal reorderPoint;

    /**
     * 计划交货期 (天)
     */
    private Integer plannedDelivTime;

    /**
     * 采购类型: E-外购 / F-自制
     */
    private String procurementType;

    /**
     * 供给清单 (现有库存+在途)
     */
    private List<SupplyEntry> supplies;

    /**
     * 需求清单 (按日期覆盖)
     */
    private List<DemandEntry> demands;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SupplyEntry {
        private String supplyType;
        private BigDecimal quantity;
        private LocalDate availableDate;
        private String refType;
        private Long refId;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DemandEntry {
        private String demandType;
        private BigDecimal quantity;
        private LocalDate requiredDate;
        private String refType;
        private Long refId;
        private Long refItemId;
    }
}
