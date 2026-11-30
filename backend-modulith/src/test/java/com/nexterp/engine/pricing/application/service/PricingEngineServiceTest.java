package com.nexterp.engine.pricing.application.service;

import com.nexterp.engine.pricing.domain.model.PricingAccessStep;
import com.nexterp.engine.pricing.domain.model.PricingConditionType;
import com.nexterp.engine.pricing.domain.model.PricingProcedureStep;
import com.nexterp.engine.pricing.domain.model.SdCondition;
import com.nexterp.engine.pricing.domain.repository.PricingAccessStepRepository;
import com.nexterp.engine.pricing.domain.repository.PricingConditionTypeRepository;
import com.nexterp.engine.pricing.domain.repository.PricingProcedureRepository;
import com.nexterp.engine.pricing.domain.repository.PricingProcedureStepRepository;
import com.nexterp.engine.pricing.domain.repository.SdConditionRepository;
import com.nexterp.engine.pricing.dto.PricingRequest;
import com.nexterp.engine.pricing.dto.PricingResult;
import com.nexterp.engine.pricing.dto.PricingStepResult;
import com.nexterp.shared.core.exception.BusinessException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * 定价引擎执行器测试 (E1)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class PricingEngineServiceTest {

    @Mock
    private PricingProcedureRepository procedureRepository;

    @Mock
    private PricingProcedureStepRepository procedureStepRepository;

    @Mock
    private PricingConditionTypeRepository conditionTypeRepository;

    @Mock
    private PricingAccessStepRepository accessStepRepository;

    @Mock
    private SdConditionRepository conditionRepository;

    @InjectMocks
    private PricingEngineService pricingEngineService;

    private PricingRequest baseRequest() {
        return PricingRequest.builder()
                .tenantId(1L)
                .customerId(100L)
                .materialId(200L)
                .qty(BigDecimal.ONE)
                .pricingDate(LocalDate.now())
                .currency("CNY")
                .build();
    }

    private PricingConditionType condType(String code, String accessSeq, String calcType,
                                          String condClass, boolean statistics, boolean mandatory) {
        return PricingConditionType.builder()
                .conditionTypeCode(code)
                .conditionTypeName(code)
                .accessSequenceCode(accessSeq)
                .calculationType(calcType)
                .condClass(condClass)
                .isStatistics(statistics)
                .isMandatory(mandatory)
                .build();
    }

    private SdCondition condition(String type, BigDecimal amount, BigDecimal rate, String calcType) {
        return SdCondition.builder()
                .conditionType(type)
                .amount(amount)
                .rate(rate)
                .calculationType(calcType)
                .build();
    }

    private void stubProcedure() {
        when(procedureRepository.existsByProcedureCodeAndTenantIdAndIsDeletedFalse("RVAA01", 1L))
                .thenReturn(true);
        when(procedureStepRepository
                .findByProcedureCodeAndTenantIdAndIsDeletedFalseAndIsActiveTrueOrderByStepNoAsc("RVAA01", 1L))
                .thenReturn(List.of(
                        step(10, "PR00"),
                        step(20, "K004"),
                        step(30, "KF00"),
                        step(40, "MWST")));
    }

    private PricingProcedureStep step(int no, String condType) {
        return PricingProcedureStep.builder()
                .stepNo(no)
                .conditionTypeCode(condType)
                .isActive(true)
                .build();
    }

    @Test
    @DisplayName("定价执行 - 四步过程全链路(P 价格+D 折扣+F 运费+T 税)")
    void testDeterminePricing_FullProcedure() {
        stubProcedure();
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("PR00", 1L))
                .thenReturn(Optional.of(condType("PR00", null, "B", "P", false, true)));
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("K004", 1L))
                .thenReturn(Optional.of(condType("K004", "AK004", "A", "D", false, false)));
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("KF00", 1L))
                .thenReturn(Optional.of(condType("KF00", "AKF00", "C", "F", false, false)));
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("MWST", 1L))
                .thenReturn(Optional.of(condType("MWST", "AMWST", "A", "T", false, true)));

        when(accessStepRepository.findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
                "AK004", 1L)).thenReturn(List.of(
                accessStep(10, "customerId", true), accessStep(20, "materialId", false)));
        when(accessStepRepository.findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
                "AKF00", 1L)).thenReturn(List.of(accessStep(10, "materialId", true)));
        when(accessStepRepository.findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
                "AMWST", 1L)).thenReturn(java.util.Collections.emptyList());

        // PR00 B 类固定单价 1000;K004 客户折扣 10%(A 类);KF00 运费 50/件(C 类);MWST 13%(A 类)
        // 条件记录带维度值(SAP 条件表主键语义:记录必须能在步骤维度上精确命中)
        SdCondition pr00 = condition("PR00", new BigDecimal("1000"), null, "B");
        pr00.setId(1L);
        SdCondition k004 = condition("K004", null, new BigDecimal("10"), "A");
        k004.setId(2L);
        k004.setCustomerId(100L);
        SdCondition kf00 = condition("KF00", new BigDecimal("50"), null, "C");
        kf00.setId(3L);
        kf00.setMaterialId(200L);
        SdCondition mwst = condition("MWST", null, new BigDecimal("13"), "A");
        mwst.setId(4L);

        when(conditionRepository.findValidConditions(eq("PR00"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(List.of(pr00));
        when(conditionRepository.findValidConditions(eq("K004"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(List.of(k004));
        when(conditionRepository.findValidConditions(eq("KF00"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(List.of(kf00));
        when(conditionRepository.findValidConditions(eq("MWST"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(List.of(mwst));

        PricingResult result = pricingEngineService.determinePricing(baseRequest());

        // 净价 = 1000 - 10% + 50 = 950
        assertEquals(0, result.getNetValue().compareTo(new BigDecimal("950")));
        // 税 = 950 × 13% = 123.5
        assertEquals(0, result.getTaxAmount().compareTo(new BigDecimal("123.5")));
        // 含税 = 1073.5
        assertEquals(0, result.getGrossValue().compareTo(new BigDecimal("1073.5")));
        // 步骤含来源条件记录ID (可复算)
        PricingStepResult mwstStep = result.getSteps().get(3);
        assertEquals(4L, mwstStep.getSourceConditionRecordId());
        assertEquals(0, mwstStep.getCalcBase().compareTo(new BigDecimal("950")));
    }

    @Test
    @DisplayName("定价执行 - 存取序列降特异性(客户折扣未命中,降级到物料维度)")
    void testDeterminePricing_AccessSequenceFallback() {
        stubProcedure();
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("PR00", 1L))
                .thenReturn(Optional.of(condType("PR00", null, "B", "P", false, true)));
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("K004", 1L))
                .thenReturn(Optional.of(condType("K004", "AK004", "A", "D", false, false)));
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("KF00", 1L))
                .thenReturn(Optional.of(condType("KF00", "AKF00", "C", "F", false, false)));
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("MWST", 1L))
                .thenReturn(Optional.of(condType("MWST", "AMWST", "A", "T", false, true)));

        when(accessStepRepository.findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
                "AK004", 1L)).thenReturn(List.of(accessStep(10, "customerId", true)));
        when(accessStepRepository.findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
                "AKF00", 1L)).thenReturn(List.of(accessStep(10, "materialId", true)));
        when(accessStepRepository.findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
                "AMWST", 1L)).thenReturn(java.util.Collections.emptyList());

        SdCondition pr00 = condition("PR00", new BigDecimal("1000"), null, "B");
        pr00.setId(1L);
        SdCondition kf00 = condition("KF00", new BigDecimal("50"), null, "C");
        kf00.setId(3L);
        kf00.setMaterialId(200L);
        SdCondition mwst = condition("MWST", null, new BigDecimal("13"), "A");
        mwst.setId(4L);

        when(conditionRepository.findValidConditions(eq("PR00"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(List.of(pr00));
        // K004 无客户维度记录 → 步骤未命中,折扣为 0
        when(conditionRepository.findValidConditions(eq("K004"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(java.util.Collections.emptyList());
        when(conditionRepository.findValidConditions(eq("KF00"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(List.of(kf00));
        when(conditionRepository.findValidConditions(eq("MWST"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(List.of(mwst));

        PricingResult result = pricingEngineService.determinePricing(baseRequest());

        // 无折扣:净价 = 1000 + 50 = 1050
        assertEquals(0, result.getNetValue().compareTo(new BigDecimal("1050")));
        PricingStepResult k004Step = result.getSteps().get(1);
        assertEquals(0, k004Step.getConditionValue().compareTo(BigDecimal.ZERO));
        assertNull(k004Step.getSourceConditionRecordId());
    }

    @Test
    @DisplayName("定价执行 - 强制条件 MWST 缺失抛异常")
    void testDeterminePricing_MandatoryTaxMissing() {
        stubProcedure();
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("PR00", 1L))
                .thenReturn(Optional.of(condType("PR00", null, "B", "P", false, true)));
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("K004", 1L))
                .thenReturn(Optional.of(condType("K004", "AK004", "A", "D", false, false)));
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("KF00", 1L))
                .thenReturn(Optional.of(condType("KF00", "AKF00", "C", "F", false, false)));
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("MWST", 1L))
                .thenReturn(Optional.of(condType("MWST", "AMWST", "A", "T", false, true)));

        when(accessStepRepository.findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
                any(), eq(1L))).thenReturn(List.of());

        SdCondition pr00 = condition("PR00", new BigDecimal("1000"), null, "B");
        when(conditionRepository.findValidConditions(any(), any(), any(), any(), eq(1L)))
                .thenReturn(java.util.Collections.emptyList());
        when(conditionRepository.findValidConditions(eq("PR00"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(List.of(pr00));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> pricingEngineService.determinePricing(baseRequest()));
        assertTrue(ex.getMessage().contains("强制条件缺失"));
    }

    @Test
    @DisplayName("定价执行 - 统计项不进净额")
    void testDeterminePricing_StatisticsNotInNet() {
        when(procedureRepository.existsByProcedureCodeAndTenantIdAndIsDeletedFalse("RVAA01", 1L))
                .thenReturn(true);
        when(procedureStepRepository
                .findByProcedureCodeAndTenantIdAndIsDeletedFalseAndIsActiveTrueOrderByStepNoAsc("RVAA01", 1L))
                .thenReturn(List.of(step(10, "PR00"), step(20, "STAT1")));

        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("PR00", 1L))
                .thenReturn(Optional.of(condType("PR00", null, "B", "P", false, true)));
        when(conditionTypeRepository.findByConditionTypeCodeAndTenantIdAndIsDeletedFalse("STAT1", 1L))
                .thenReturn(Optional.of(condType("STAT1", null, "B", "F", true, false)));

        SdCondition pr00 = condition("PR00", new BigDecimal("1000"), null, "B");
        SdCondition stat1 = condition("STAT1", new BigDecimal("999"), null, "B");
        when(conditionRepository.findValidConditions(eq("PR00"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(List.of(pr00));
        when(conditionRepository.findValidConditions(eq("STAT1"), eq(100L), eq(200L), any(), eq(1L)))
                .thenReturn(List.of(stat1));

        PricingResult result = pricingEngineService.determinePricing(baseRequest());

        // 统计项 999 不进净额:净价仍为 1000
        assertEquals(0, result.getNetValue().compareTo(new BigDecimal("1000")));
        PricingStepResult statStep = result.getSteps().get(1);
        assertTrue(statStep.getStatistical());
    }

    @Test
    @DisplayName("定价执行 - 过程不存在抛异常")
    void testDeterminePricing_ProcedureNotFound() {
        when(procedureRepository.existsByProcedureCodeAndTenantIdAndIsDeletedFalse("RVAA01", 1L))
                .thenReturn(false);

        BusinessException ex = assertThrows(BusinessException.class,
                () -> pricingEngineService.determinePricing(baseRequest()));
        assertTrue(ex.getMessage().contains("定价过程不存在"));
    }

    private PricingAccessStep accessStep(int stepNo, String fieldName, boolean required) {
        return PricingAccessStep.builder()
                .accessSequenceCode("SEQ")
                .stepNo(stepNo)
                .fieldName(fieldName)
                .isRequired(required)
                .build();
    }
}
