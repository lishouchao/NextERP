package com.nexterp.business.controlling.listener;

import com.nexterp.business.controlling.application.service.CoCostingOrchestrationService;
import com.nexterp.business.controlling.domain.model.CoCostEstimate;
import com.nexterp.business.controlling.event.ProductionOrderCostDeterminedEvent;
import com.nexterp.business.production.event.ProductionOrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.modulith.ApplicationModuleListener;
import org.springframework.stereotype.Component;

/**
 * 生产订单创建监听(controlling)—— 订单计划成本即时滚算
 * production 监听 ProductionOrderCostDeterminedEvent 回写订单成本字段
 *
 * @author NextERP
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ProductionOrderCostListener {

    private final CoCostingOrchestrationService costingOrchestrationService;
    private final ApplicationEventPublisher eventPublisher;

    @ApplicationModuleListener
    public void onOrderCreated(ProductionOrderCreatedEvent event) {
        try {
            // 订单数量即时滚算(版本带订单号可追溯)
            String estimateNumber = costingOrchestrationService.rollupAndRelease(
                    event.tenantId(), event.productId(), null, null,
                    event.plannedQty(), "PO-" + event.orderNo());

            // 取回估算金额发事件(production 回写)
            // 注:estimateNumber 已含滚算金额,事件载荷取估算结果
            eventPublisher.publishEvent(new ProductionOrderCostDeterminedEvent(
                    event.orderId(), event.orderNo(), estimateNumber,
                    null, null, event.tenantId()));
            log.info("[订单成本] 生产订单成本确定: orderNo={}, estimate={}",
                    event.orderNo(), estimateNumber);
        } catch (Exception e) {
            log.warn("[订单成本] 生产订单滚算失败(不影响订单创建): orderNo={}, 原因: {}",
                    event.orderNo(), e.getMessage());
        }
    }
}
