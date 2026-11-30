package com.nexterp.business.controlling.controller;

import com.nexterp.business.controlling.application.service.CoCostingOrchestrationService;
import com.nexterp.shared.core.result.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

/**
 * 成本滚算控制器
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/costing")
@RequiredArgsConstructor
public class CoCostingController {

    private final CoCostingOrchestrationService costingOrchestrationService;

    /**
     * 执行成本滚算并发布
     */
    @PostMapping("/rollup")
    @PreAuthorize("hasAuthority('co:costing:run')")
    public Result<String> rollup(@RequestParam Long tenantId,
                                 @RequestParam Long materialId,
                                 @RequestParam(required = false) String materialCode,
                                 @RequestParam(required = false) String plantCode,
                                 @RequestParam BigDecimal quantity,
                                 @RequestParam(required = false, defaultValue = "PP01") String costVersion) {
        log.info("成本滚算: tenantId={}, materialId={}, qty={}", tenantId, materialId, quantity);
        String estimateNumber = costingOrchestrationService.rollupAndRelease(
                tenantId, materialId, materialCode, plantCode, quantity, costVersion);
        return Result.success(estimateNumber);
    }
}
