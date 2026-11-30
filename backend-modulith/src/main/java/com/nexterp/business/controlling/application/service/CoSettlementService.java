package com.nexterp.business.controlling.application.service;

import com.nexterp.business.controlling.domain.model.CoCostElement;
import com.nexterp.business.controlling.domain.model.CoInternalOrder;
import com.nexterp.business.controlling.domain.model.CoLineItem;
import com.nexterp.business.controlling.domain.model.CoSettlementRule;
import com.nexterp.business.controlling.domain.repository.CoCostElementRepository;
import com.nexterp.business.controlling.domain.repository.CoInternalOrderRepository;
import com.nexterp.business.controlling.event.SettlementExecutedEvent;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 内部订单结算执行器 (对标 SAP KO88 简化)
 * 按结算规则展开:每接收方双行 COEP(贷订单对象/借接收方对象);
 * FI 联动仅 receiverType=05(G/L)——CO 内部结转不产生 FI 凭证
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CoSettlementService {

    private final CoInternalOrderRepository internalOrderRepository;
    private final CoCostElementRepository costElementRepository;
    private final CoLineItemService lineItemService;
    private final CoObjectNrService objectNrService;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional(rollbackFor = Exception.class)
    public SettlementExecutedEvent executeSettlement(Long internalOrderId, Long tenantId) {
        CoInternalOrder order = internalOrderRepository.findById(internalOrderId)
                .orElseThrow(() -> new BusinessException("内部订单不存在: id=" + internalOrderId));

        if (!"02".equals(order.getOrderStatus()) && !"03".equals(order.getOrderStatus())) {
            throw new BusinessException("仅已下达/技术完成的订单允许结算,当前: " + order.getOrderStatus());
        }

        List<CoSettlementRule> rules = order.getSettlementRules();
        LocalDate today = LocalDate.now();
        List<CoSettlementRule> validRules = rules.stream()
                .filter(r -> (r.getValidFrom() == null || !today.isBefore(r.getValidFrom()))
                        && (r.getValidTo() == null || !today.isAfter(r.getValidTo())))
                .toList();
        if (validRules.isEmpty()) {
            throw new BusinessException("订单无有效期内结算规则: " + order.getOrderNumber());
        }

        BigDecimal actualCost = order.getActualCost() != null ? order.getActualCost() : BigDecimal.ZERO;
        BigDecimal allocated = order.getAllocatedAmount() != null ? order.getAllocatedAmount() : BigDecimal.ZERO;
        BigDecimal pending = actualCost.subtract(allocated);
        if (pending.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("无待结算余额: actual=" + actualCost + " allocated=" + allocated);
        }

        // 展开金额
        List<BigDecimal> amounts = expandAmounts(order, validRules, pending);

        String orderObjNr = objectNrService.build(
                CoObjectNrService.TYPE_INTERNAL_ORDER, order.getOrderNumber());
        Integer fiscalYear = today.getYear();
        BigDecimal totalSettled = BigDecimal.ZERO;
        List<SettlementExecutedEvent.ReceiverLine> receiverLines = new ArrayList<>();

        for (int i = 0; i < validRules.size(); i++) {
            CoSettlementRule rule = validRules.get(i);
            BigDecimal amount = amounts.get(i);
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }

            String receiverObjNr = buildReceiverObjNr(rule);

            // 双行 COEP:贷订单对象(成本转出)+ 借接收方对象
            lineItemService.post(CoLineItem.builder()
                    .fiscalYear(fiscalYear)
                    .period(today.getMonthValue())
                    .postingDate(today)
                    .objNr(orderObjNr)
                    .businessTransaction("SETL")
                    .valueType("SET")
                    .costElementId(rule.getSettlementCostElementId())
                    .costElementCode(rule.getSettlementCostElementCode())
                    .amount(amount)
                    .debitCredit("C")
                    .parObjType(parseReceiverType(rule.getReceiverType()))
                    .parObjCode(rule.getReceiverCode())
                    .sourceRefType("IO")
                    .sourceRefId(order.getId())
                    .tenantId(tenantId)
                    .build());

            lineItemService.post(CoLineItem.builder()
                    .fiscalYear(fiscalYear)
                    .period(today.getMonthValue())
                    .postingDate(today)
                    .objNr(receiverObjNr)
                    .businessTransaction("SETL")
                    .valueType("SET")
                    .costElementId(rule.getSettlementCostElementId())
                    .costElementCode(rule.getSettlementCostElementCode())
                    .amount(amount)
                    .debitCredit("D")
                    .parObjType(CoObjectNrService.TYPE_INTERNAL_ORDER)
                    .parObjCode(order.getOrderNumber())
                    .sourceRefType("IO")
                    .sourceRefId(order.getId())
                    .tenantId(tenantId)
                    .build());

            totalSettled = totalSettled.add(amount);
            receiverLines.add(new SettlementExecutedEvent.ReceiverLine(
                    rule.getReceiverType(), rule.getReceiverCode(), amount));
        }

        // 更新已结算
        order.setAllocatedAmount(allocated.add(totalSettled));
        internalOrderRepository.save(order);

        SettlementExecutedEvent event = new SettlementExecutedEvent(
                order.getId(), order.getOrderNumber(), totalSettled, receiverLines, tenantId);
        eventPublisher.publishEvent(event);
        log.info("[结算] 订单 {} 结算完成: 待结 {} 实结 {} 接收方 {}",
                order.getOrderNumber(), pending, totalSettled, receiverLines.size());
        return event;
    }

    /**
     * 按 settlementType 展开各规则金额(比例尾差归末行/金额末条截断/全额)
     */
    private List<BigDecimal> expandAmounts(CoInternalOrder order, List<CoSettlementRule> rules,
                                           BigDecimal pending) {
        List<BigDecimal> amounts = new ArrayList<>();
        String settlementType = order.getSettlementType() != null ? order.getSettlementType() : "01";

        switch (settlementType) {
            case "01" -> { // 比例
                BigDecimal allocated = BigDecimal.ZERO;
                for (int i = 0; i < rules.size(); i++) {
                    BigDecimal pct = rules.get(i).getSettlementPercentage() != null
                            ? rules.get(i).getSettlementPercentage() : BigDecimal.ZERO;
                    BigDecimal amount = pending.multiply(pct)
                            .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
                    if (i == rules.size() - 1) {
                        amount = pending.subtract(allocated); // 尾差归末行
                    } else {
                        allocated = allocated.add(amount);
                    }
                    amounts.add(amount);
                }
            }
            case "02" -> { // 金额
                BigDecimal remaining = pending;
                for (int i = 0; i < rules.size(); i++) {
                    BigDecimal amount = rules.get(i).getSettlementAmount() != null
                            ? rules.get(i).getSettlementAmount() : BigDecimal.ZERO;
                    amount = amount.min(remaining);
                    amounts.add(amount);
                    remaining = remaining.subtract(amount);
                }
            }
            case "03" -> amounts.add(pending); // 全额
            default -> throw new BusinessException("未知结算类型: " + settlementType);
        }
        return amounts;
    }

    private String buildReceiverObjNr(CoSettlementRule rule) {
        return switch (rule.getReceiverType()) {
            case "01" -> objectNrService.build(CoObjectNrService.TYPE_COST_CENTER, rule.getReceiverCode());
            case "02" -> objectNrService.build(CoObjectNrService.TYPE_INTERNAL_ORDER, rule.getReceiverCode());
            default -> objectNrService.build(CoObjectNrService.TYPE_GL, rule.getReceiverCode());
        };
    }

    private String parseReceiverType(String receiverType) {
        return switch (receiverType) {
            case "01" -> CoObjectNrService.TYPE_COST_CENTER;
            case "02" -> CoObjectNrService.TYPE_INTERNAL_ORDER;
            default -> CoObjectNrService.TYPE_GL;
        };
    }
}
