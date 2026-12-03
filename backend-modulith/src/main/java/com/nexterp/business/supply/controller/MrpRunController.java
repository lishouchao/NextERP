package com.nexterp.business.supply.controller;

import com.nexterp.business.supply.application.service.MrpOrchestrationService;
import com.nexterp.engine.mrp.domain.model.MrpRunHeader;
import com.nexterp.engine.mrp.domain.repository.MrpRunHeaderRepository;
import com.nexterp.shared.core.exception.BusinessException;
import com.nexterp.shared.core.result.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * MRP 运行控制器
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/mrp")
@RequiredArgsConstructor
public class MrpRunController {

    private final MrpOrchestrationService mrpOrchestrationService;
    private final MrpRunHeaderRepository runHeaderRepository;
    private final com.nexterp.engine.mrp.domain.repository.MrpPlannedOrderRepository plannedOrderRepository;

    /**
     * 执行 MRP Run
     */
    @PostMapping("/run")
    @PreAuthorize("hasAuthority('mm:mrp:run')")
    public Result<String> runMrp(@RequestParam Long tenantId,
                                 @RequestParam(required = false) List<Long> plantIds,
                                 @RequestParam(required = false) List<String> mrpControllers) {
        log.info("MRP 运行: tenantId={}, plantIds={}, mrpControllers={}", tenantId, plantIds, mrpControllers);
        String runNo = mrpOrchestrationService.runMrp(tenantId, plantIds, mrpControllers);
        return Result.success(runNo);
    }

    /**
     * 运行历史列表
     */
    @GetMapping("/runs")
    @PreAuthorize("hasAuthority('mm:mrp:view')")
    public Result<List<MrpRunHeader>> listRuns(@RequestParam Long tenantId) {
        return Result.success(runHeaderRepository
                .findByTenantIdAndIsDeletedFalseOrderByStartedAtDesc(tenantId));
    }

    /**
     * 查询运行结果
     */
    @GetMapping("/runs/{runNo}")
    @PreAuthorize("hasAuthority('mm:mrp:view')")
    public Result<MrpRunHeader> getRun(@PathVariable String runNo) {
        MrpRunHeader header = runHeaderRepository.findByRunNoAndIsDeletedFalse(runNo)
                .orElseThrow(() -> new BusinessException("MRP 运行不存在: " + runNo));
        return Result.success(header);
    }

    /**
     * 运行的计划订单 (展开行明细)
     */
    @GetMapping("/runs/{runNo}/planned-orders")
    @PreAuthorize("hasAuthority('mm:mrp:view')")
    public Result<java.util.List<com.nexterp.engine.mrp.domain.model.MrpPlannedOrder>> getPlannedOrders(
            @PathVariable String runNo) {
        MrpRunHeader header = runHeaderRepository.findByRunNoAndIsDeletedFalse(runNo)
                .orElseThrow(() -> new BusinessException("MRP 运行不存在: " + runNo));
        return Result.success(plannedOrderRepository.findByRunHeaderIdAndIsDeletedFalse(header.getId()));
    }
}
