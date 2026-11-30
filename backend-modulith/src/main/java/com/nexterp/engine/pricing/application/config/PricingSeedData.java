package com.nexterp.engine.pricing.application.config;

import com.nexterp.engine.pricing.domain.model.PricingAccessStep;
import com.nexterp.engine.pricing.domain.model.PricingConditionType;
import com.nexterp.engine.pricing.domain.model.PricingProcedure;
import com.nexterp.engine.pricing.domain.model.PricingProcedureStep;
import com.nexterp.engine.pricing.domain.model.SdCondition;
import com.nexterp.engine.pricing.domain.repository.PricingAccessStepRepository;
import com.nexterp.engine.pricing.domain.repository.PricingConditionTypeRepository;
import com.nexterp.engine.pricing.domain.repository.PricingProcedureRepository;
import com.nexterp.engine.pricing.domain.repository.PricingProcedureStepRepository;
import com.nexterp.engine.pricing.domain.repository.SdConditionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 定价引擎种子数据 (E1)
 * 预置 RVAA01 标准定价过程四步 + 条件类型定义 + MWST 13% 条件记录
 * 幂等:按编码已存在跳过
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PricingSeedData implements ApplicationRunner {

    public static final long DEFAULT_TENANT_ID = 1L;

    private final PricingProcedureRepository procedureRepository;
    private final PricingProcedureStepRepository procedureStepRepository;
    private final PricingConditionTypeRepository conditionTypeRepository;
    private final PricingAccessStepRepository accessStepRepository;
    private final SdConditionRepository conditionRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void run(ApplicationArguments args) {
        seedConditionTypes();
        seedAccessSteps();
        seedProcedure();
        seedProcedureSteps();
        seedTaxConditionRecord();
    }

    private void seedConditionTypes() {
        upsertConditionType("PR00", "标准价格", null, "B", "P", false, true);
        upsertConditionType("K004", "客户折扣", "AK004", "A", "D", false, false);
        upsertConditionType("KF00", "运费", "AKF00", "C", "F", false, false);
        upsertConditionType("MWST", "增值税", "AMWST", "A", "T", false, true);
        upsertConditionType("ZC10", "客户等级折扣", "AZC10", "A", "D", false, false);
    }

    private void upsertConditionType(String code, String name, String accessSeq,
                                     String calcType, String condClass,
                                     boolean statistics, boolean mandatory) {
        if (conditionTypeRepository.existsByConditionTypeCodeAndTenantIdAndIsDeletedFalse(
                code, DEFAULT_TENANT_ID)) {
            return;
        }
        conditionTypeRepository.save(PricingConditionType.builder()
                .conditionTypeCode(code)
                .conditionTypeName(name)
                .accessSequenceCode(accessSeq)
                .calculationType(calcType)
                .condClass(condClass)
                .isStatistics(statistics)
                .isMandatory(mandatory)
                .tenantId(DEFAULT_TENANT_ID)
                .build());
        log.info("[定价种子] 条件类型 {} ({}) 已就绪", code, name);
    }

    private void seedAccessSteps() {
        // K004:客户维度优先,降级到通配
        upsertAccessStep("AK004", 10, "customerId", true);
        upsertAccessStep("AK004", 20, "materialId", false);
        // KF00:物料维度
        upsertAccessStep("AKF00", 10, "materialId", true);
        // MWST:通配(税率全局)
        // ZC10:客户维度
        upsertAccessStep("AZC10", 10, "customerId", true);
    }

    private void upsertAccessStep(String seq, int stepNo, String fieldName, boolean required) {
        List<PricingAccessStep> existing = accessStepRepository
                .findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(seq, DEFAULT_TENANT_ID);
        boolean exists = existing.stream().anyMatch(s -> s.getStepNo().equals(stepNo));
        if (exists) {
            return;
        }
        accessStepRepository.save(PricingAccessStep.builder()
                .accessSequenceCode(seq)
                .stepNo(stepNo)
                .fieldName(fieldName)
                .isRequired(required)
                .tenantId(DEFAULT_TENANT_ID)
                .build());
    }

    private void seedProcedure() {
        if (procedureRepository.existsByProcedureCodeAndTenantIdAndIsDeletedFalse(
                "RVAA01", DEFAULT_TENANT_ID)) {
            return;
        }
        procedureRepository.save(PricingProcedure.builder()
                .procedureCode("RVAA01")
                .procedureName("标准定价过程")
                .description("SAP 标准销售定价过程 (E1 种子)")
                .tenantId(DEFAULT_TENANT_ID)
                .build());
        log.info("[定价种子] 定价过程 RVAA01 已就绪");
    }

    private void seedProcedureSteps() {
        upsertProcedureStep(10, "PR00", null);
        upsertProcedureStep(20, "K004", null);
        upsertProcedureStep(30, "KF00", null);
        upsertProcedureStep(40, "MWST", "01");
    }

    private void upsertProcedureStep(int stepNo, String condType, String subTotal) {
        List<PricingProcedureStep> existing = procedureStepRepository
                .findByProcedureCodeAndTenantIdAndIsDeletedFalseAndIsActiveTrueOrderByStepNoAsc(
                        "RVAA01", DEFAULT_TENANT_ID);
        boolean exists = existing.stream().anyMatch(s -> s.getStepNo().equals(stepNo));
        if (exists) {
            return;
        }
        procedureStepRepository.save(PricingProcedureStep.builder()
                .procedureCode("RVAA01")
                .stepNo(stepNo)
                .conditionTypeCode(condType)
                .subTotalKey(subTotal)
                .isActive(true)
                .tenantId(DEFAULT_TENANT_ID)
                .build());
    }

    /**
     * MWST 13% 条件记录 (税率配置数据,非代码硬编码)
     */
    private void seedTaxConditionRecord() {
        List<SdCondition> existing = conditionRepository.findValidConditions(
                "MWST", null, null, LocalDate.now(), DEFAULT_TENANT_ID);
        if (!existing.isEmpty()) {
            return;
        }
        conditionRepository.save(SdCondition.builder()
                .conditionType("MWST")
                .conditionRecord("MWST0001")
                .conditionItem(1)
                // 税率百分数 (引擎 A 类计算 = 基值 × rate / 100)
                .rate(new BigDecimal("13"))
                .priceUnit(1)
                .calculationType("A")
                .validFrom(LocalDate.of(2000, 1, 1))
                .validTo(LocalDate.of(9999, 12, 31))
                .tenantId(DEFAULT_TENANT_ID)
                .build());
        log.info("[定价种子] MWST 税率条件记录 (13%) 已就绪");
    }
}
