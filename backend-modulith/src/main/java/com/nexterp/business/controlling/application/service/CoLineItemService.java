package com.nexterp.business.controlling.application.service;

import com.nexterp.business.controlling.domain.model.CoInternalOrder;
import com.nexterp.business.controlling.domain.model.CoLineItem;
import com.nexterp.business.controlling.domain.repository.CoInternalOrderRepository;
import com.nexterp.business.controlling.domain.repository.CoLineItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * CO 行项目服务 —— 统一写入入口
 * OR 前缀 + ACT 值类型时同步累加内部订单 actualCost(结算行不累加防自膨胀)
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CoLineItemService {

    private final CoLineItemRepository lineItemRepository;
    private final CoInternalOrderRepository internalOrderRepository;
    private final CoObjectNrService objectNrService;

    /**
     * CO 行项目统一过账入口
     */
    @Transactional(rollbackFor = Exception.class)
    public CoLineItem post(CoLineItem lineItem) {
        CoLineItem saved = lineItemRepository.save(lineItem);

        // 实际成本入订单对象:借方加、贷方减(结算贷方即成本转出)
        if (CoObjectNrService.TYPE_INTERNAL_ORDER.equals(objectNrService.parseType(saved.getObjNr()))
                && "ACT".equals(saved.getValueType())) {
            String orderNumber = objectNrService.parseCode(saved.getObjNr());
            internalOrderRepository.findByOrderNumberAndTenantIdAndIsDeletedFalse(
                            orderNumber, saved.getTenantId())
                    .ifPresent(order -> {
                        BigDecimal delta = "D".equals(saved.getDebitCredit())
                                ? saved.getAmount() : saved.getAmount().negate();
                        BigDecimal current = order.getActualCost() != null ? order.getActualCost() : BigDecimal.ZERO;
                        order.setActualCost(current.add(delta));
                        internalOrderRepository.save(order);
                    });
        }

        log.info("[COEP] 行项目入账: obj={}, txn={}, valueType={}, {} {}",
                saved.getObjNr(), saved.getBusinessTransaction(), saved.getValueType(),
                saved.getDebitCredit(), saved.getAmount());
        return saved;
    }
}
