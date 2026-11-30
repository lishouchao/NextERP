package com.nexterp.business.finance.listener;

import com.nexterp.business.finance.application.service.FiAutoPostingService;
import com.nexterp.business.supply.event.InvoiceVerifiedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * MM 发票校验 → FI 自动记账 (E3 起配置驱动: FiPostingRule MM_INVOICE)
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FiMmInvoiceEventListener {

    private final FiAutoPostingService fiAutoPostingService;

    @ApplicationModuleListener
    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = Exception.class)
    public void handleInvoiceVerified(InvoiceVerifiedEvent event) {
        log.info("收到发票校验事件: invoiceNumber={}, grossAmount={}",
                event.invoiceNumber(), event.grossAmount());

        fiAutoPostingService.post(FiAutoPostingService.FiAutoPostingCommand.builder()
                .businessEvent("MM_INVOICE")
                .tenantId(event.tenantId())
                .sourceType("MM")
                .sourceDocument(event.invoiceNumber())
                .grossAmount(event.grossAmount())
                .vendorId(event.vendorId())
                .itemRef(event.invoiceNumber())
                .build());
    }
}
