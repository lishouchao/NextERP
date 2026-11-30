package com.nexterp.business.finance.controller;

import com.nexterp.business.finance.application.service.FiProfitCenterService;
import com.nexterp.business.finance.domain.model.FiProfitCenter;
import com.nexterp.shared.core.result.PageResult;
import com.nexterp.shared.core.result.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * 利润中心主数据控制器
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/finance/profit-centers")
@RequiredArgsConstructor
public class FiProfitCenterController {

    private final FiProfitCenterService profitCenterService;

    @PostMapping
    @PreAuthorize("hasAuthority('finance:profit-center:add')")
    public Result<Long> createProfitCenter(@Valid @RequestBody FiProfitCenter profitCenter) {
        Long id = profitCenterService.createProfitCenter(profitCenter);
        return Result.success(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:profit-center:edit')")
    public Result<FiProfitCenter> updateProfitCenter(@PathVariable Long id,
                                                     @Valid @RequestBody FiProfitCenter profitCenter) {
        FiProfitCenter updated = profitCenterService.updateProfitCenter(id, profitCenter);
        return Result.success(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:profit-center:delete')")
    public Result<Void> deleteProfitCenter(@PathVariable Long id) {
        profitCenterService.deleteProfitCenter(id);
        return Result.success();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:profit-center:view')")
    public Result<FiProfitCenter> getProfitCenterById(@PathVariable Long id) {
        FiProfitCenter profitCenter = profitCenterService.getProfitCenterById(id);
        return Result.success(profitCenter);
    }

    @GetMapping("/valid-on")
    @PreAuthorize("hasAuthority('finance:profit-center:view')")
    public Result<FiProfitCenter> getProfitCenterValidOn(@RequestParam String profitCenterCode,
                                                         @RequestParam Long controllingAreaId,
                                                         @RequestParam Long tenantId,
                                                         @RequestParam(required = false) LocalDate date) {
        FiProfitCenter profitCenter = profitCenterService.getProfitCenterValidOn(profitCenterCode,
                controllingAreaId, tenantId, date == null ? LocalDate.now() : date);
        return Result.success(profitCenter);
    }

    @GetMapping("/segments")
    @PreAuthorize("hasAuthority('finance:profit-center:view')")
    public Result<List<FiProfitCenter>> listProfitCenterSegments(@RequestParam String profitCenterCode,
                                                                 @RequestParam Long controllingAreaId,
                                                                 @RequestParam Long tenantId) {
        List<FiProfitCenter> segments = profitCenterService.listProfitCenterSegments(
                profitCenterCode, controllingAreaId, tenantId);
        return Result.success(segments);
    }

    @PostMapping("/page")
    @PreAuthorize("hasAuthority('finance:profit-center:view')")
    public Result<PageResult<FiProfitCenter>> listProfitCenters(@RequestParam Long tenantId,
                                                                @RequestParam(defaultValue = "1") Integer current,
                                                                @RequestParam(defaultValue = "10") Integer size) {
        Page<FiProfitCenter> page = profitCenterService.listProfitCenters(tenantId,
                PageRequest.of(current - 1, size));
        PageResult<FiProfitCenter> result = PageResult.<FiProfitCenter>builder()
                .records(page.getContent())
                .total(page.getTotalElements())
                .current(page.getNumber() + 1)
                .size(page.getSize())
                .build();
        return Result.success(result);
    }
}
