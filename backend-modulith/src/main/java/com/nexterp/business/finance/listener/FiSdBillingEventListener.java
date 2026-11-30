package com.nexterp.business.finance.listener;

import com.nexterp.business.finance.application.service.FiAutoPostingService;
import com.nexterp.business.sales.event.BillingPostedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * SD 开票过账 → FI 自动记账 (E3 起配置驱动: FiPostingRule SD_BILLING)
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FiSdBillingEventListener {

    private final FiAutoPostingService fiAutoPostingService;

    @ApplicationModuleListener
    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = Exception.class)
    public void handleBillingPosted(BillingPostedEvent event) {
        log.info("收到开票过账事件: billingNumber={}, netValue={}, taxAmount={}",
                event.billingNumber(), event.netValue(), event.taxAmount());

        fiAutoPostingService.post(FiAutoPostingService.FiAutoPostingCommand.builder()
                .businessEvent("SD_BILLING")
                .tenantId(event.tenantId())
                .sourceType("SD")
                .sourceDocument(event.billingNumber())
                .netValue(event.netValue())
                .taxAmount(event.taxAmount())
                .grossAmount(event.netValue().add(event.taxAmount()))
                .customerId(event.customerId())
                .itemRef(event.billingNumber())
                .build());
    }
}
