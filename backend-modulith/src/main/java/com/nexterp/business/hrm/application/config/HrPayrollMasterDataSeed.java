package com.nexterp.business.hrm.application.config;

import com.nexterp.business.hrm.domain.model.HrWageType;
import com.nexterp.business.hrm.domain.repository.HrWageTypeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * 薪资主数据种子 (E4):八条标准工资类型(结构化估值特征)
 * 幂等:按编码已存在跳过
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class HrPayrollMasterDataSeed implements ApplicationRunner {

    public static final long DEFAULT_TENANT_ID = 1L;

    private final HrWageTypeRepository wageTypeRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void run(ApplicationArguments args) {
        // 1001 基本工资:估值基准=IT0008 basicSalary
        seed("1001", "基本工资", "1", "1", null, null,
                2, "basicSalary", null, "D", 10, true, true, true);
        // 1002 岗位工资:估值基准=IT0008 positionSalary
        seed("1002", "岗位工资", "1", "1", null, null,
                2, "positionSalary", null, "D", 20, true, true, true);
        // 1003 绩效工资:比例 × IT0008 performanceTotal
        seed("1003", "绩效工资", "1", "2", new BigDecimal("100"), null,
                2, "performanceTotal", null, "D", 30, true, true, true);
        // 2001 加班费:小时工资示例(固定,客户可改比例×统计)
        seed("2001", "加班费", "2", "1", null, null,
                3, "overtimeHoursNormal", null, "D", 40, true, false, false);
        // 4001 其他扣款:固定额占位(客户按需配置)
        seed("4001", "其他扣款", "4", "1", null, null,
                null, null, null, "C", 60, false, false, false);
        // 5001 社保个人:引擎内社保步骤计算,工资类型行用于结果展示(结构化估值占位)
        seed("5001", "社保个人部分", "5", "3", null, null,
                null, null, null, "C", 70, false, false, false);
        // 6001 公积金个人
        seed("6001", "公积金个人部分", "6", "3", null, null,
                null, null, null, "C", 80, false, false, false);
        // 7001 个人所得税:累进税率
        seed("7001", "个人所得税", "7", "4", null, null,
                null, null, "TAX_PROGRESSIVE", "C", 90, false, false, false);
        log.info("[薪资种子] 工资类型八条已就绪");
    }

    private void seed(String code, String name, String category, String calcType,
                      BigDecimal ratio, BigDecimal fixedAmount,
                      Integer valuationBase, String baseWageTypeCode, String operator,
                      String dcIndicator, int sortOrder, boolean taxable, boolean social, boolean fund) {
        if (wageTypeRepository.findByWageTypeCodeAndTenantIdAndIsDeletedFalse(code, DEFAULT_TENANT_ID).isPresent()) {
            return;
        }
        wageTypeRepository.save(HrWageType.builder()
                .wageTypeCode(code)
                .wageTypeName(name)
                .wageCategory(category)
                .calcType(calcType)
                .ratio(ratio)
                .fixedAmount(fixedAmount)
                .valuationBase(valuationBase)
                .baseWageTypeCode(baseWageTypeCode)
                .operator(operator)
                .dcIndicator(dcIndicator)
                .sortOrder(sortOrder)
                .isTaxable(taxable)
                .isSocialBase(social)
                .isFundBase(fund)
                .status(1)
                .tenantId(DEFAULT_TENANT_ID)
                .build());
        log.info("[薪资种子] 工资类型 {} ({}) 已就绪", code, name);
    }
}
