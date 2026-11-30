package com.nexterp.business.finance.controller;

import com.nexterp.business.finance.application.service.FiOpenItemService;
import com.nexterp.shared.core.result.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * AR/AP 未清项控制器
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/finance/open-items")
@RequiredArgsConstructor
public class FiOpenItemController {

    private final FiOpenItemService openItemService;

    /**
     * 账龄分析 (四桶: 0-30/31-60/61-90/90+,按伙伴聚合)
     */
    @GetMapping("/aging")
    @PreAuthorize("hasAuthority('finance:open-item:view')")
    public Result<List<Map<String, Object>>> getAging(
            @RequestParam Long tenantId,
            @RequestParam String openItemType,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate asOfDate) {
        return Result.success(openItemService.getAging(tenantId, openItemType, asOfDate));
    }
}
