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
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 定价引擎执行器
 * 配置驱动:过程步骤表 → 条件类型 → 存取序列 → 条件记录,四级元数据检索
 * 执行器不理解任何具体客户规则,只执行配置
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PricingEngineService {

    public static final String DEFAULT_PROCEDURE = "RVAA01";

    private final PricingProcedureRepository procedureRepository;
    private final PricingProcedureStepRepository procedureStepRepository;
    private final PricingConditionTypeRepository conditionTypeRepository;
    private final PricingAccessStepRepository accessStepRepository;
    private final SdConditionRepository conditionRepository;

    /**
     * 执行定价
     */
    public PricingResult determinePricing(PricingRequest request) {
        String procedureCode = Optional.ofNullable(request.getProcedureCode())
                .filter(s -> !s.isBlank())
                .orElse(DEFAULT_PROCEDURE);
        LocalDate pricingDate = Optional.ofNullable(request.getPricingDate()).orElse(LocalDate.now());
        BigDecimal qty = Optional.ofNullable(request.getQty()).orElse(BigDecimal.ONE);

        if (!procedureRepository.existsByProcedureCodeAndTenantIdAndIsDeletedFalse(
                procedureCode, request.getTenantId())) {
            throw new BusinessException("定价过程不存在: " + procedureCode);
        }

        List<PricingProcedureStep> steps = procedureStepRepository
                .findByProcedureCodeAndTenantIdAndIsDeletedFalseAndIsActiveTrueOrderByStepNoAsc(
                        procedureCode, request.getTenantId());
        if (steps.isEmpty()) {
            throw new BusinessException("定价过程无步骤: " + procedureCode);
        }

        BigDecimal priceBase = null;
        BigDecimal netTotal = BigDecimal.ZERO;
        BigDecimal taxTotal = BigDecimal.ZERO;
        List<PricingStepResult> stepResults = new ArrayList<>();

        for (PricingProcedureStep step : steps) {
            PricingConditionType condType = conditionTypeRepository
                    .findByConditionTypeCodeAndTenantIdAndIsDeletedFalse(
                            step.getConditionTypeCode(), request.getTenantId())
                    .orElseThrow(() -> new BusinessException("条件类型未定义: " + step.getConditionTypeCode()));

            Optional<SdCondition> record = findConditionRecord(condType, request, pricingDate);

            if (record.isEmpty()) {
                if (Boolean.TRUE.equals(condType.getIsMandatory())) {
                    throw new BusinessException("强制条件缺失: " + step.getConditionTypeCode());
                }
                stepResults.add(PricingStepResult.builder()
                        .stepNo(step.getStepNo())
                        .conditionTypeCode(step.getConditionTypeCode())
                        .conditionValue(BigDecimal.ZERO)
                        .statistical(Boolean.TRUE.equals(condType.getIsStatistics()))
                        .build());
                continue;
            }

            SdCondition condition = record.get();
            BigDecimal baseValue = resolveBaseValue(condType.getCondClass(), priceBase, netTotal, qty, condition);
            BigDecimal value = calculateValue(condType.getCalculationType(), condition, baseValue, qty);

            stepResults.add(PricingStepResult.builder()
                    .stepNo(step.getStepNo())
                    .conditionTypeCode(step.getConditionTypeCode())
                    .conditionValue(value)
                    .calcBase(baseValue)
                    .rate(resolveRate(condition))
                    .statistical(Boolean.TRUE.equals(condType.getIsStatistics()))
                    .sourceConditionRecordId(condition.getId())
                    .build());

            // 类别效应:P 设价格基;D 折扣减、F 运费加(非统计);T 类改税额累计(不改净额)
            switch (condType.getCondClass()) {
                case "P" -> {
                    priceBase = value;
                    netTotal = netTotal.add(value);
                }
                case "D" -> {
                    if (!Boolean.TRUE.equals(condType.getIsStatistics())) {
                        netTotal = netTotal.subtract(value);
                    }
                }
                case "F" -> {
                    if (!Boolean.TRUE.equals(condType.getIsStatistics())) {
                        netTotal = netTotal.add(value);
                    }
                }
                case "T" -> taxTotal = taxTotal.add(value);
                default -> {
                    if (!Boolean.TRUE.equals(condType.getIsStatistics())) {
                        netTotal = netTotal.add(value);
                    }
                }
            }
        }

        BigDecimal netValue = netTotal.setScale(2, RoundingMode.HALF_UP);
        BigDecimal taxAmount = taxTotal.setScale(2, RoundingMode.HALF_UP);
        BigDecimal grossValue = netValue.add(taxAmount);

        return PricingResult.builder()
                .procedureCode(procedureCode)
                .pricingDate(pricingDate)
                .currency(request.getCurrency())
                .basePrice(priceBase)
                .netValue(netValue)
                .taxAmount(taxAmount)
                .grossValue(grossValue)
                .steps(stepResults)
                .build();
    }

    /**
     * 存取序列降特异性检索:按步骤顺序取首个命中的条件记录
     */
    private Optional<SdCondition> findConditionRecord(PricingConditionType condType,
                                                      PricingRequest request,
                                                      LocalDate pricingDate) {
        if (condType.getAccessSequenceCode() == null || condType.getAccessSequenceCode().isBlank()) {
            // 无存取序列:全维度通配检索
            return conditionRepository.findValidConditions(
                    condType.getConditionTypeCode(),
                    request.getCustomerId(), request.getMaterialId(),
                    pricingDate, request.getTenantId()).stream().findFirst();
        }

        List<PricingAccessStep> accessSteps = accessStepRepository
                .findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
                        condType.getAccessSequenceCode(), request.getTenantId());
        if (accessSteps.isEmpty()) {
            // 序列未配置步骤:回退全维度通配检索
            return conditionRepository.findValidConditions(
                    condType.getConditionTypeCode(),
                    request.getCustomerId(), request.getMaterialId(),
                    pricingDate, request.getTenantId()).stream().findFirst();
        }

        for (PricingAccessStep accessStep : accessSteps) {
            List<SdCondition> candidates = conditionRepository.findValidConditions(
                    condType.getConditionTypeCode(),
                    request.getCustomerId(), request.getMaterialId(),
                    pricingDate, request.getTenantId());

            Optional<SdCondition> matched = candidates.stream()
                    .filter(c -> matchesStep(c, accessStep, request))
                    .findFirst();
            if (matched.isPresent()) {
                return matched;
            }
        }
        return Optional.empty();
    }

    /**
     * 步骤维度匹配:fieldName 等值,null 维度通配;required 维度请求缺失则本步跳过
     */
    private boolean matchesStep(SdCondition condition, PricingAccessStep accessStep, PricingRequest request) {
        return switch (accessStep.getFieldName()) {
            case "customerId" -> request.getCustomerId() != null
                    && condition.getCustomerId() != null
                    && condition.getCustomerId().equals(request.getCustomerId());
            case "materialId" -> request.getMaterialId() != null
                    && condition.getMaterialId() != null
                    && condition.getMaterialId().equals(request.getMaterialId());
            case "salesOrgId" -> request.getSalesOrgId() != null
                    && condition.getSalesOrgId() != null
                    && condition.getSalesOrgId().equals(request.getSalesOrgId());
            case "distributionChannel" -> request.getDistributionChannel() != null
                    && condition.getDistributionChannel() != null
                    && condition.getDistributionChannel().equals(request.getDistributionChannel());
            default -> false;
        };
    }

    /**
     * 基值链:P 类基值=单价记录自身;D/F 对当前净额;T 对净额小计
     */
    private BigDecimal resolveBaseValue(String condClass, BigDecimal priceBase, BigDecimal netTotal,
                                        BigDecimal qty, SdCondition condition) {
        return switch (condClass) {
            case "P" -> condition.getAmount() != null ? condition.getAmount() : BigDecimal.ZERO;
            case "T" -> netTotal;
            case "D", "F" -> netTotal;
            default -> priceBase != null ? priceBase : BigDecimal.ZERO;
        };
    }

    /**
     * 按 calculationType 计算:A=base×rate% B=amount(固定额) C=amount×qty
     */
    private BigDecimal calculateValue(String calculationType, SdCondition condition,
                                      BigDecimal baseValue, BigDecimal qty) {
        BigDecimal amount = condition.getAmount() != null ? condition.getAmount() : BigDecimal.ZERO;
        BigDecimal rate = condition.getRate() != null ? condition.getRate() : BigDecimal.ZERO;

        return switch (calculationType) {
            case "A" -> baseValue.multiply(rate).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
            case "B" -> amount;
            case "C" -> amount.multiply(qty).setScale(2, RoundingMode.HALF_UP);
            default -> amount;
        };
    }

    private BigDecimal resolveRate(SdCondition condition) {
        return condition.getRate() != null ? condition.getRate()
                : condition.getAmount();
    }
}
