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
     * 未清项明细列表
     */
    @GetMapping
    @PreAuthorize("hasAuthority('finance:open-item:view')")
    public Result<java.util.List<com.nexterp.business.finance.domain.model.FiOpenItem>> listOpenItems(
            @RequestParam Long tenantId,
            @RequestParam String openItemType,
            @RequestParam(required = false) Long partnerId) {
        java.util.List<com.nexterp.business.finance.domain.model.FiOpenItem> items = openItemService
                .listOpenItems(tenantId, openItemType, partnerId);
        return Result.success(items);
    }

    /**
     * 清账 (回写凭证行三字段+开项 CLEARED+发事件)
     */
    @PostMapping("/clear")
    @PreAuthorize("hasAuthority('finance:open-item:clear')")
    public Result<Void> clearItems(@RequestParam Long tenantId,
                                   @RequestParam Integer clearingFiscalYear,
                                   @RequestParam Long clearingDocId,
                                   @RequestBody java.util.List<OpenItemRefRequest> refs) {
        java.util.List<FiOpenItemService.OpenItemRef> refList = refs.stream()
                .map(r -> FiOpenItemService.OpenItemRef.builder()
                        .refFiscalYear(r.getRefFiscalYear())
                        .refEntryId(r.getRefEntryId())
                        .refLineItem(r.getRefLineItem())
                        .build())
                .toList();
        openItemService.clearItems(tenantId, refList, clearingFiscalYear, clearingDocId);
        return Result.success();
    }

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

    /**
     * 清账引用请求体
     */
    @lombok.Data
    public static class OpenItemRefRequest {
        private Integer refFiscalYear;
        private Long refEntryId;
        private Integer refLineItem;
    }
}
