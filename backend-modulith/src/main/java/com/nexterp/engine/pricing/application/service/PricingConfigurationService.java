package com.nexterp.engine.pricing.application.service;

import com.nexterp.engine.pricing.domain.model.PricingAccessStep;
import com.nexterp.engine.pricing.domain.model.PricingConditionType;
import com.nexterp.engine.pricing.domain.model.PricingProcedure;
import com.nexterp.engine.pricing.domain.model.PricingProcedureStep;
import com.nexterp.engine.pricing.domain.repository.PricingAccessStepRepository;
import com.nexterp.engine.pricing.domain.repository.PricingConditionTypeRepository;
import com.nexterp.engine.pricing.domain.repository.PricingProcedureRepository;
import com.nexterp.engine.pricing.domain.repository.PricingProcedureStepRepository;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 定价配置服务 —— 四件套配置面 CRUD
 * 客户零代码交付的入口:新增定价规则 = 建条件类型 + 存取步骤 + 过程步骤 + 条件记录
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PricingConfigurationService {

    private final PricingConditionTypeRepository conditionTypeRepository;
    private final PricingAccessStepRepository accessStepRepository;
    private final PricingProcedureRepository procedureRepository;
    private final PricingProcedureStepRepository procedureStepRepository;

    // ---------- 条件类型 ----------

    @Transactional(rollbackFor = Exception.class)
    public Long createConditionType(PricingConditionType conditionType) {
        if (conditionTypeRepository.existsByConditionTypeCodeAndTenantIdAndIsDeletedFalse(
                conditionType.getConditionTypeCode(), conditionType.getTenantId())) {
            throw new BusinessException("条件类型已存在: " + conditionType.getConditionTypeCode());
        }
        PricingConditionType saved = conditionTypeRepository.save(conditionType);
        log.info("创建条件类型: {} ({})", saved.getConditionTypeCode(), saved.getConditionTypeName());
        return saved.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteConditionType(Long id) {
        PricingConditionType conditionType = conditionTypeRepository.findById(id)
                .orElseThrow(() -> new BusinessException("条件类型不存在: id=" + id));
        conditionType.setIsDeleted(true);
        conditionTypeRepository.save(conditionType);
    }

    public PricingConditionType getConditionType(String conditionTypeCode, Long tenantId) {
        return conditionTypeRepository
                .findByConditionTypeCodeAndTenantIdAndIsDeletedFalse(conditionTypeCode, tenantId)
                .orElseThrow(() -> new BusinessException("条件类型不存在: " + conditionTypeCode));
    }

    // ---------- 存取序列步骤 ----------

    @Transactional(rollbackFor = Exception.class)
    public Long createAccessStep(PricingAccessStep accessStep) {
        PricingAccessStep saved = accessStepRepository.save(accessStep);
        log.info("创建存取步骤: seq={} step={} field={}",
                saved.getAccessSequenceCode(), saved.getStepNo(), saved.getFieldName());
        return saved.getId();
    }

    public List<PricingAccessStep> listAccessSteps(String accessSequenceCode, Long tenantId) {
        return accessStepRepository
                .findByAccessSequenceCodeAndTenantIdAndIsDeletedFalseOrderByStepNoAsc(
                        accessSequenceCode, tenantId);
    }

    // ---------- 定价过程 ----------

    @Transactional(rollbackFor = Exception.class)
    public Long createProcedure(PricingProcedure procedure) {
        if (procedureRepository.existsByProcedureCodeAndTenantIdAndIsDeletedFalse(
                procedure.getProcedureCode(), procedure.getTenantId())) {
            throw new BusinessException("定价过程已存在: " + procedure.getProcedureCode());
        }
        PricingProcedure saved = procedureRepository.save(procedure);
        log.info("创建定价过程: {} ({})", saved.getProcedureCode(), saved.getProcedureName());
        return saved.getId();
    }

    public PricingProcedure getProcedure(String procedureCode, Long tenantId) {
        return procedureRepository.findByProcedureCodeAndTenantIdAndIsDeletedFalse(procedureCode, tenantId)
                .orElseThrow(() -> new BusinessException("定价过程不存在: " + procedureCode));
    }

    // ---------- 过程步骤 ----------

    @Transactional(rollbackFor = Exception.class)
    public Long createProcedureStep(PricingProcedureStep step) {
        PricingProcedureStep saved = procedureStepRepository.save(step);
        log.info("创建过程步骤: proc={} step={} cond={}",
                saved.getProcedureCode(), saved.getStepNo(), saved.getConditionTypeCode());
        return saved.getId();
    }

    public List<PricingProcedureStep> listProcedureSteps(String procedureCode, Long tenantId) {
        return procedureStepRepository
                .findByProcedureCodeAndTenantIdAndIsDeletedFalseAndIsActiveTrueOrderByStepNoAsc(
                        procedureCode, tenantId);
    }
}
