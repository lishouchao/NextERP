package com.nexterp.business.finance.controller;

import com.nexterp.business.finance.application.service.FiControllingAreaService;
import com.nexterp.business.finance.domain.model.FiControllingArea;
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
 * 控制范围主数据控制器
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/finance/controlling-areas")
@RequiredArgsConstructor
public class FiControllingAreaController {

    private final FiControllingAreaService controllingAreaService;

    @PostMapping
    @PreAuthorize("hasAuthority('finance:controlling-area:add')")
    public Result<Long> createControllingArea(@Valid @RequestBody FiControllingArea area) {
        Long id = controllingAreaService.createControllingArea(area);
        return Result.success(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:controlling-area:edit')")
    public Result<FiControllingArea> updateControllingArea(@PathVariable Long id,
                                                           @Valid @RequestBody FiControllingArea area) {
        FiControllingArea updated = controllingAreaService.updateControllingArea(id, area);
        return Result.success(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:controlling-area:delete')")
    public Result<Void> deleteControllingArea(@PathVariable Long id) {
        controllingAreaService.deleteControllingArea(id);
        return Result.success();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:controlling-area:view')")
    public Result<FiControllingArea> getControllingAreaById(@PathVariable Long id) {
        FiControllingArea area = controllingAreaService.getControllingAreaById(id);
        return Result.success(area);
    }

    @GetMapping("/code/{controllingAreaCode}")
    @PreAuthorize("hasAuthority('finance:controlling-area:view')")
    public Result<FiControllingArea> getControllingAreaByCode(@PathVariable String controllingAreaCode,
                                                              @RequestParam Long tenantId) {
        FiControllingArea area = controllingAreaService.getControllingAreaByCode(controllingAreaCode, tenantId);
        return Result.success(area);
    }

    @GetMapping("/valid-on")
    @PreAuthorize("hasAuthority('finance:controlling-area:view')")
    public Result<List<FiControllingArea>> listValidControllingAreasOn(@RequestParam Long tenantId,
                                                                       @RequestParam(required = false) LocalDate date) {
        List<FiControllingArea> list = controllingAreaService.listValidControllingAreasOn(tenantId,
                date == null ? LocalDate.now() : date);
        return Result.success(list);
    }

    @PostMapping("/page")
    @PreAuthorize("hasAuthority('finance:controlling-area:view')")
    public Result<PageResult<FiControllingArea>> listControllingAreas(@RequestParam Long tenantId,
                                                                      @RequestParam(defaultValue = "1") Integer current,
                                                                      @RequestParam(defaultValue = "10") Integer size) {
        Page<FiControllingArea> page = controllingAreaService.listControllingAreas(tenantId,
                PageRequest.of(current - 1, size));
        PageResult<FiControllingArea> result = PageResult.<FiControllingArea>builder()
                .records(page.getContent())
                .total(page.getTotalElements())
                .current(page.getNumber() + 1)
                .size(page.getSize())
                .build();
        return Result.success(result);
    }
}
