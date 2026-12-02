package com.nexterp.business.hrm.event;

import java.math.BigDecimal;

/**
 * 薪资运行完成事件 (仅批次聚合数,无个人明细——脱敏合规)
 * OrgMind 消费投影人力成本结构
 *
 * @author NextERP
 */
public record PayrollRunCompletedEvent(
        String runNo,
        String batchNo,
        String payrollPeriod,
        String companyCode,
        Integer employeeCount,
        BigDecimal totalGross,
        BigDecimal totalDeduction,
        BigDecimal totalTax,
        BigDecimal totalNet,
        String status,
        Long tenantId
) {
}
