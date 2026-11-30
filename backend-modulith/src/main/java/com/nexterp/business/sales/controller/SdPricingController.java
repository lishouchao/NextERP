package com.nexterp.business.sales.controller;

import com.nexterp.business.sales.application.service.SdConditionService;
import com.nexterp.engine.pricing.domain.model.PricingProcedure;
import com.nexterp.engine.pricing.domain.repository.PricingProcedureRepository;
import com.nexterp.shared.core.result.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 定价控制器
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/sd/pricing")
@RequiredArgsConstructor
public class SdPricingController {

    private final SdConditionService conditionService;
    private final PricingProcedureRepository pricingProcedureRepository;

    /**
     * 定价预览
     *
     * @param tenantId     租户ID
     * @param customerId   客户ID
     * @param materialId   物料ID
     * @param qty          数量
     * @param pricingDate  定价日期
     * @return 定价预览结果
     */
    @PostMapping("/preview")
    @PreAuthorize("hasAuthority('sd:pricing:view')")
    public Result<Map<String, Object>> previewPricing(
            @RequestParam Long tenantId,
            @RequestParam Long customerId,
            @RequestParam Long materialId,
            @RequestParam BigDecimal qty,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate pricingDate) {
        log.info("定价预览, tenantId={}, customerId={}, materialId={}, qty={}, pricingDate={}",
                tenantId, customerId, materialId, qty, pricingDate);
        return Result.success(conditionService.previewPricing(tenantId, customerId, materialId, qty, pricingDate));
    }

    /**
     * 查询定价过程列表 (E1 起读定价过程配置表)
     *
     * @param tenantId 租户ID
     * @return 定价过程列表
     */
    @GetMapping("/pricing-procedures")
    @PreAuthorize("hasAuthority('sd:pricing:view')")
    public Result<List<Map<String, Object>>> listPricingProcedures(@RequestParam Long tenantId) {
        log.info("查询定价过程列表, tenantId={}", tenantId);
        List<PricingProcedure> procedures = pricingProcedureRepository
                .findAll().stream()
                .filter(p -> p.getTenantId().equals(tenantId) && !Boolean.TRUE.equals(p.getIsDeleted()))
                .collect(Collectors.toList());
        List<Map<String, Object>> result = procedures.stream()
                .map(p -> {
                    Map<String, Object> item = new HashMap<>();
                    item.put("code", p.getProcedureCode());
                    item.put("name", p.getProcedureName());
                    item.put("description", p.getDescription());
                    return item;
                })
                .collect(Collectors.toList());
        return Result.success(result);
    }
}
