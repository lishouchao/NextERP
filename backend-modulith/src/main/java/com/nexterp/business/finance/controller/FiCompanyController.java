package com.nexterp.business.finance.controller;

import com.nexterp.business.finance.application.service.FiCompanyService;
import com.nexterp.business.finance.domain.model.FiCompany;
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
 * 公司代码主数据控制器
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/finance/companies")
@RequiredArgsConstructor
public class FiCompanyController {

    private final FiCompanyService companyService;

    @PostMapping
    @PreAuthorize("hasAuthority('finance:company:add')")
    public Result<Long> createCompany(@Valid @RequestBody FiCompany company) {
        Long id = companyService.createCompany(company);
        return Result.success(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:company:edit')")
    public Result<FiCompany> updateCompany(@PathVariable Long id, @Valid @RequestBody FiCompany company) {
        FiCompany updated = companyService.updateCompany(id, company);
        return Result.success(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:company:delete')")
    public Result<Void> deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);
        return Result.success();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:company:view')")
    public Result<FiCompany> getCompanyById(@PathVariable Long id) {
        FiCompany company = companyService.getCompanyById(id);
        return Result.success(company);
    }

    @GetMapping("/code/{companyCode}")
    @PreAuthorize("hasAuthority('finance:company:view')")
    public Result<FiCompany> getCompanyByCode(@PathVariable String companyCode,
                                              @RequestParam Long tenantId) {
        FiCompany company = companyService.getCompanyByCode(companyCode, tenantId);
        return Result.success(company);
    }

    @GetMapping("/valid-on")
    @PreAuthorize("hasAuthority('finance:company:view')")
    public Result<List<FiCompany>> listValidCompaniesOn(@RequestParam Long tenantId,
                                                        @RequestParam(required = false) LocalDate date) {
        List<FiCompany> list = companyService.listValidCompaniesOn(tenantId,
                date == null ? LocalDate.now() : date);
        return Result.success(list);
    }

    @PostMapping("/page")
    @PreAuthorize("hasAuthority('finance:company:view')")
    public Result<PageResult<FiCompany>> listCompanies(@RequestParam Long tenantId,
                                                       @RequestParam(defaultValue = "1") Integer current,
                                                       @RequestParam(defaultValue = "10") Integer size) {
        Page<FiCompany> page = companyService.listCompanies(tenantId, PageRequest.of(current - 1, size));
        PageResult<FiCompany> result = PageResult.<FiCompany>builder()
                .records(page.getContent())
                .total(page.getTotalElements())
                .current(page.getNumber() + 1)
                .size(page.getSize())
                .build();
        return Result.success(result);
    }
}
