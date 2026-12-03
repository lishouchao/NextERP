package com.nexterp.business.hrm.controller;

import com.nexterp.business.hrm.application.service.HrWageTypeService;
import com.nexterp.business.hrm.domain.model.HrWageType;
import com.nexterp.shared.core.exception.BusinessException;
import com.nexterp.shared.core.result.PageResult;
import com.nexterp.shared.core.result.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 工资类型控制器 (E4 配置面维护,结构化估值特征)
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/hrm/wage-types")
@RequiredArgsConstructor
public class HrWageTypeController {

    private final HrWageTypeService wageTypeService;

    /**
     * 分页查询 (keyword 匹配编码/名称)
     */
    @GetMapping
    @PreAuthorize("hasAuthority('hr:wage-type:view')")
    public Result<PageResult<HrWageType>> search(@RequestParam Long tenantId,
                                                 @RequestParam(required = false) String keyword,
                                                 @RequestParam(defaultValue = "1") Integer current,
                                                 @RequestParam(defaultValue = "20") Integer size) {
        Page<HrWageType> page = wageTypeService.search(tenantId, keyword, PageRequest.of(current - 1, size));
        PageResult<HrWageType> result = PageResult.<HrWageType>builder()
                .records(page.getContent())
                .total(page.getTotalElements())
                .current(page.getNumber() + 1)
                .size(page.getSize())
                .build();
        return Result.success(result);
    }

    @GetMapping("/all")
    @PreAuthorize("hasAuthority('hr:wage-type:view')")
    public Result<List<HrWageType>> listAll(@RequestParam Long tenantId) {
        return Result.success(wageTypeService.getByTenantId(tenantId));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('hr:wage-type:view')")
    public Result<HrWageType> getById(@PathVariable Long id) {
        return Result.success(wageTypeService.getById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('hr:wage-type:add')")
    public Result<Long> create(@Valid @RequestBody HrWageType wageType) {
        return Result.success(wageTypeService.create(wageType));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('hr:wage-type:edit')")
    public Result<HrWageType> update(@PathVariable Long id, @Valid @RequestBody HrWageType wageType) {
        return Result.success(wageTypeService.update(id, wageType));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAuthority('hr:wage-type:edit')")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        wageTypeService.updateStatus(id, status);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('hr:wage-type:delete')")
    public Result<Void> delete(@PathVariable Long id) {
        wageTypeService.delete(id);
        return Result.success();
    }
}
