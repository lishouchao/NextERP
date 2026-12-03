package com.nexterp.engine.pricing.interfaces;

import com.nexterp.engine.pricing.application.service.PricingConfigurationService;
import com.nexterp.engine.pricing.domain.model.PricingAccessStep;
import com.nexterp.engine.pricing.domain.model.PricingConditionType;
import com.nexterp.engine.pricing.domain.model.PricingProcedure;
import com.nexterp.engine.pricing.domain.model.PricingProcedureStep;
import com.nexterp.shared.core.exception.BusinessException;
import com.nexterp.shared.core.result.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 定价配置控制器 —— 引擎配置面(条件类型/存取序列/定价过程)
 * 引擎模块内聚:仅注入本模块 Service
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/pricing")
@RequiredArgsConstructor
public class PricingConfigurationController {

    private final PricingConfigurationService configurationService;

    // ── 条件类型 ──

    @PostMapping("/condition-types")
    @PreAuthorize("hasAuthority('sd:pricing:add')")
    public Result<Long> createConditionType(@Valid @RequestBody PricingConditionType conditionType) {
        return Result.success(configurationService.createConditionType(conditionType));
    }

    @GetMapping("/condition-types")
    @PreAuthorize("hasAuthority('sd:pricing:view')")
    public Result<PricingConditionType> getConditionType(@RequestParam String conditionTypeCode,
                                                         @RequestParam Long tenantId) {
        try {
            return Result.success(configurationService.getConditionType(conditionTypeCode, tenantId));
        } catch (BusinessException e) {
            return Result.success(null);
        }
    }

    @DeleteMapping("/condition-types/{id}")
    @PreAuthorize("hasAuthority('sd:pricing:delete')")
    public Result<Void> deleteConditionType(@PathVariable Long id) {
        configurationService.deleteConditionType(id);
        return Result.success();
    }

    // ── 存取序列 ──

    @PostMapping("/access-steps")
    @PreAuthorize("hasAuthority('sd:pricing:add')")
    public Result<Long> createAccessStep(@Valid @RequestBody PricingAccessStep accessStep) {
        return Result.success(configurationService.createAccessStep(accessStep));
    }

    @GetMapping("/access-steps")
    @PreAuthorize("hasAuthority('sd:pricing:view')")
    public Result<List<PricingAccessStep>> listAccessSteps(@RequestParam String accessSequenceCode,
                                                           @RequestParam Long tenantId) {
        return Result.success(configurationService.listAccessSteps(accessSequenceCode, tenantId));
    }

    // ── 定价过程 ──

    @PostMapping("/procedures")
    @PreAuthorize("hasAuthority('sd:pricing:add')")
    public Result<Long> createProcedure(@Valid @RequestBody PricingProcedure procedure) {
        return Result.success(configurationService.createProcedure(procedure));
    }

    @GetMapping("/procedures")
    @PreAuthorize("hasAuthority('sd:pricing:view')")
    public Result<PricingProcedure> getProcedure(@RequestParam String procedureCode,
                                                 @RequestParam Long tenantId) {
        try {
            return Result.success(configurationService.getProcedure(procedureCode, tenantId));
        } catch (BusinessException e) {
            return Result.success(null);
        }
    }

    // ── 过程步骤 ──

    @PostMapping("/procedure-steps")
    @PreAuthorize("hasAuthority('sd:pricing:add')")
    public Result<Long> createProcedureStep(@Valid @RequestBody PricingProcedureStep step) {
        return Result.success(configurationService.createProcedureStep(step));
    }

    @GetMapping("/procedure-steps")
    @PreAuthorize("hasAuthority('sd:pricing:view')")
    public Result<List<PricingProcedureStep>> listProcedureSteps(@RequestParam String procedureCode,
                                                                 @RequestParam Long tenantId) {
        return Result.success(configurationService.listProcedureSteps(procedureCode, tenantId));
    }
}
