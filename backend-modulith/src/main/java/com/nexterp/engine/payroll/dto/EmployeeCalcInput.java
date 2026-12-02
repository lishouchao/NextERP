package com.nexterp.engine.payroll.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 员工薪资计算输入 (纯 DTO,hrm 编排层经 Facade 装配)
 *
 * @author NextERP
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeCalcInput {

    private Long tenantId;

    private Long employeeId;

    private String employeeNo;

    private String employeeName;

    private String companyCode;

    private Integer payrollYear;

    private Integer payrollMonth;

    /**
     * IT0008 当前月度工资项 (键: basicSalary/positionSalary/performanceTotal/seniorityPay/allowance 项等)
     */
    private Map<String, BigDecimal> it0008Items;

    /**
     * 月度考勤统计
     */
    private AttendanceSummarySnapshot attendance;

    /**
     * 员工级社保金额 (HrIt0591,可为空=按城市配置算)
     */
    private BigDecimal employeeSocialPersonal;

    /**
     * 员工级公积金个人金额 (HrIt0592,可为空)
     */
    private BigDecimal employeeFundPersonal;

    /**
     * 社保公积金计算配置 (员工级金额为空时使用)
     */
    private InsuranceConfigSnapshot insuranceConfig;

    /**
     * 工资类型链 (启用,按 sortOrder 原始序)
     */
    private List<WageTypeLine> wageTypes;

    /**
     * 个税税率表 (年度,引擎外查好传入)
     */
    private List<TaxBracketLine> taxBrackets;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AttendanceSummarySnapshot {
        private BigDecimal workDays;
        private BigDecimal absenceDays;
        private BigDecimal overtimeHoursNormal;
        private BigDecimal overtimeHoursWeekend;
        private BigDecimal overtimeHoursHoliday;
        /**
         * 员工月度专项附加扣除总额 (HR 录入)
         */
        private BigDecimal taxDeductionMonthly;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class InsuranceConfigSnapshot {
        private BigDecimal socialBaseMin;
        private BigDecimal socialBaseMax;
        private BigDecimal fundBaseMin;
        private BigDecimal fundBaseMax;
        private BigDecimal socialPersonalRate;
        private BigDecimal fundPersonalRate;
        /**
         * 社保基数来源 (员工 IT0591.socialBase 或 IT0008 月度合计)
         */
        private BigDecimal socialBase;
        private BigDecimal fundBase;
    }

    /**
     * 工资类型行 (HrWageType 快照)
     */
    @Data
    @Builder(toBuilder = true)
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WageTypeLine {
        private String wageTypeCode;
        private String wageTypeName;
        private String wageCategory;
        /**
         * 1 固定金额 / 2 按比例 / 3 结构化估值 / 4 累进税率
         */
        private String calcType;
        private BigDecimal fixedAmount;
        /**
         * 百分数
         */
        private BigDecimal ratio;
        private BigDecimal baseMin;
        private BigDecimal baseMax;
        private Boolean isTaxable;
        private Boolean isSocialBase;
        private Boolean isFundBase;
        /**
         * D 应发 / C 扣款
         */
        private String dcIndicator;
        private Integer sortOrder;
        // ── 结构化估值特征 (E4) ──
        /**
         * 1 固定额 / 2 IT0008 项 / 3 月度统计值 / 4 社保基数 / 5 公积金基数 / 6 前序工资类型 / 7 应税剩余
         */
        private Integer valuationBase;
        private String baseWageTypeCode;
        private String operator;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TaxBracketLine {
        private Integer bracketLevel;
        private BigDecimal lowerBound;
        private BigDecimal upperBound;
        private BigDecimal rate;
        private BigDecimal quickDeduction;
    }
}
