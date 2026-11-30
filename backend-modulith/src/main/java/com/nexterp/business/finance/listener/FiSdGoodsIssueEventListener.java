package com.nexterp.business.finance.listener;

import com.nexterp.business.finance.application.service.FiAutoPostingService;
import com.nexterp.business.sales.event.GoodsIssuePostedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * SD 发货过账 → FI 自动记账 (E3 起配置驱动: FiPostingRule MM_GI,零金额 DRAFT 待成本回写)
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FiSdGoodsIssueEventListener {

    private final FiAutoPostingService fiAutoPostingService;

    @ApplicationModuleListener
    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = Exception.class)
    public void handleGoodsIssuePosted(GoodsIssuePostedEvent event) {
        log.info("收到发货过账事件: deliveryNumber={}", event.deliveryNumber());

        fiAutoPostingService.post(FiAutoPostingService.FiAutoPostingCommand.builder()
                .businessEvent("MM_GI")
                .tenantId(event.tenantId())
                .sourceType("SD")
                .sourceDocument(event.deliveryNumber())
                .itemRef(event.deliveryNumber())
                .draft(true)
                .build());
    }
}
