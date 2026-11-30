package com.nexterp.engine.costing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 工艺工序工时费率信息 (ProductionBomFacade 输出)
 *
 * @author NextERP
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoutingActivityInfo {

    private Integer sequenceNo;

    private Long workCenterId;

    /**
     * 标准人时 (分钟)
     */
    private BigDecimal standardManHours;

    /**
     * 标准机时 (分钟)
     */
    private BigDecimal standardMachineHours;

    private BigDecimal laborRate;

    private BigDecimal machineRate;

    private BigDecimal variableOverheadRate;

    private BigDecimal fixedOverheadRate;
}
