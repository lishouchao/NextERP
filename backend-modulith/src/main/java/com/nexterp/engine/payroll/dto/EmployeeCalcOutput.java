package com.nexterp.engine.payroll.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * 员工薪资计算输出
 *
 * @author NextERP
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeCalcOutput {

    private Long employeeId;

    private String employeeNo;

    private String employeeName;

    /**
     * 应发合计
     */
    private BigDecimal grossPay;

    /**
     * 扣款合计 (社保+公积金+个税+其他)
     */
    private BigDecimal totalDeduction;

    private BigDecimal socialPersonal;

    private BigDecimal fundPersonal;

    private BigDecimal incomeTax;

    /**
     * 实发
     */
    private BigDecimal netPay;

    /**
     * 明细行 (逐工资类型一行)
     */
    private List<ValuationLine> lines;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ValuationLine {
        private String wageTypeCode;
        private String wageTypeName;
        private String wageCategory;
        private String dcIndicator;
        /**
         * 计算基准 (估值特征解析结果)
         */
        private BigDecimal calcBase;
        private BigDecimal calcRatio;
        private BigDecimal amount;
        private Integer sortOrder;
    }
}
