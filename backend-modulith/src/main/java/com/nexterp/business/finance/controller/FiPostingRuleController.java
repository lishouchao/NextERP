package com.nexterp.business.finance.controller;

import com.nexterp.business.finance.domain.model.FiPostingRule;
import com.nexterp.business.finance.domain.repository.FiPostingRuleRepository;
import com.nexterp.shared.core.exception.BusinessException;
import com.nexterp.shared.core.result.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 自动记账规则控制器 (E3 配置面维护)
 *
 * @author NextERP
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/finance/posting-rules")
@RequiredArgsConstructor
public class FiPostingRuleController {

    private final FiPostingRuleRepository postingRuleRepository;

    @GetMapping
    @PreAuthorize("hasAuthority('finance:posting-rule:view')")
    public Result<List<FiPostingRule>> listRules(@RequestParam Long tenantId,
                                                 @RequestParam(required = false) String businessEvent) {
        List<FiPostingRule> rules = postingRuleRepository
                .findByBusinessEventAndTenantIdAndIsDeletedFalseOrderByLineItemAsc(
                        businessEvent != null ? businessEvent : "SD_BILLING", tenantId);
        if (businessEvent != null) {
            return Result.success(rules);
        }
        // 全量:四事件合并
        List<FiPostingRule> all = new java.util.ArrayList<>();
        for (String event : List.of("SD_BILLING", "MM_GR", "MM_INVOICE", "MM_GI")) {
            all.addAll(postingRuleRepository
                    .findByBusinessEventAndTenantIdAndIsDeletedFalseOrderByLineItemAsc(event, tenantId));
        }
        return Result.success(all);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('finance:posting-rule:add')")
    public Result<Long> createRule(@Valid @RequestBody FiPostingRule rule) {
        FiPostingRule saved = postingRuleRepository.save(rule);
        log.info("[记账规则] 创建: {}-{} {} {}", saved.getBusinessEvent(), saved.getLineItem(),
                saved.getDebitCredit(), saved.getAccountCode());
        return Result.success(saved.getId());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:posting-rule:edit')")
    public Result<FiPostingRule> updateRule(@PathVariable Long id,
                                           @Valid @RequestBody FiPostingRule rule) {
        FiPostingRule existing = postingRuleRepository.findById(id)
                .orElseThrow(() -> new BusinessException("记账规则不存在: id=" + id));
        existing.setAccountCode(rule.getAccountCode());
        existing.setAccountId(rule.getAccountId());
        existing.setAccountName(rule.getAccountName());
        existing.setDebitCredit(rule.getDebitCredit());
        existing.setAmountSource(rule.getAmountSource());
        existing.setPartnerSource(rule.getPartnerSource());
        existing.setItemTextTemplate(rule.getItemTextTemplate());
        existing.setCompanyCode(rule.getCompanyCode());
        existing.setDocumentTypeCode(rule.getDocumentTypeCode());
        return Result.success(postingRuleRepository.save(existing));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('finance:posting-rule:delete')")
    public Result<Void> deleteRule(@PathVariable Long id) {
        FiPostingRule rule = postingRuleRepository.findById(id)
                .orElseThrow(() -> new BusinessException("记账规则不存在: id=" + id));
        rule.setIsDeleted(true);
        postingRuleRepository.save(rule);
        return Result.success();
    }
}
