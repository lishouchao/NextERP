package com.nexterp.business.finance.listener;

import com.nexterp.business.finance.application.service.FiAutoPostingService;
import com.nexterp.business.supply.event.GoodsReceiptPostedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * MM 收货过账 → FI 自动记账 (E3 起配置驱动: FiPostingRule MM_GR)
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FiMmGoodsReceiptEventListener {

    private final FiAutoPostingService fiAutoPostingService;

    @ApplicationModuleListener
    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = Exception.class)
    public void handleGoodsReceiptPosted(GoodsReceiptPostedEvent event) {
        log.info("收到收货过账事件: materialDocument={}, totalAmount={}",
                event.materialDocument(), event.totalAmount());

        fiAutoPostingService.post(FiAutoPostingService.FiAutoPostingCommand.builder()
                .businessEvent("MM_GR")
                .tenantId(event.tenantId())
                .sourceType("MM")
                .sourceDocument(event.materialDocument())
                .grossAmount(event.totalAmount())
                .itemRef(event.materialDocument())
                .build());
    }
}
