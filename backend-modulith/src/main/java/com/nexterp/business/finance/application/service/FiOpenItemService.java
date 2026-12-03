package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiJournalEntryItm;
import com.nexterp.business.finance.domain.model.FiOpenItem;
import com.nexterp.business.finance.domain.repository.FiJournalEntryItmRepository;
import com.nexterp.business.finance.domain.repository.FiOpenItemRepository;
import com.nexterp.business.finance.event.OpenItemClearedEvent;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * AR/AP 未清项服务 —— 开项生成(自动记账同事务)/清账/账龄
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FiOpenItemService {

    private final FiOpenItemRepository openItemRepository;
    private final FiJournalEntryItmRepository itmRepository;
    private final ApplicationEventPublisher eventPublisher;

    /**
     * 生成开项(自动记账同事务调用)
     */
    @Transactional(rollbackFor = Exception.class)
    public FiOpenItem createOpenItem(Long tenantId, String openItemType, Long partnerId, String partnerCode,
                                     String companyCode, String currencyCode, BigDecimal amount,
                                     Integer refFiscalYear, Long refEntryId, Integer refLineItem,
                                     LocalDate documentDate) {
        FiOpenItem item = FiOpenItem.builder()
                .openItemType(openItemType)
                .partnerId(partnerId)
                .partnerCode(partnerCode)
                .companyCode(companyCode)
                .currencyCode(currencyCode)
                .amount(amount)
                .refFiscalYear(refFiscalYear)
                .refEntryId(refEntryId)
                .refLineItem(refLineItem)
                .documentDate(documentDate)
                .dueDate(documentDate)
                .clearingStatus("OPEN")
                .tenantId(tenantId)
                .build();
        item = openItemRepository.save(item);
        log.info("[未清项] 开项生成: type={}, partner={}, amount={}, ref={}/{}-{}",
                openItemType, partnerId, amount, refFiscalYear, refEntryId, refLineItem);
        return item;
    }

    /**
     * 清账引用三元组
     */
    @Data
    @Builder
    public static class OpenItemRef {
        private Integer refFiscalYear;
        private Long refEntryId;
        private Integer refLineItem;
    }

    /**
     * 清账:回写凭证行 clearing 三字段 + 开项置 CLEARED + 发事件
     *
     * @param clearingDocId       清账凭证 ID(外部传入,如收款凭证)
     * @param clearingFiscalYear  清账凭证年度
     */
    @Transactional(rollbackFor = Exception.class)
    public void clearItems(Long tenantId, List<OpenItemRef> refs,
                           Integer clearingFiscalYear, Long clearingDocId) {
        if (refs == null || refs.isEmpty()) {
            throw new BusinessException("清账列表为空");
        }
        List<Long> clearedIds = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        Long partnerId = null;
        String openItemType = null;

        for (OpenItemRef ref : refs) {
            FiJournalEntryItm itm = itmRepository
                    .findByFiscalYearAndHeaderIdAndLineItemAndTenantIdAndIsDeletedFalse(
                            ref.getRefFiscalYear(), ref.getRefEntryId(), ref.getRefLineItem(), tenantId)
                    .orElseThrow(() -> new BusinessException("凭证行不存在: "
                            + ref.getRefFiscalYear() + "/" + ref.getRefEntryId() + "-" + ref.getRefLineItem()));

            itm.setClearingDate(LocalDate.now());
            itm.setClearingDocId(clearingDocId);
            itm.setClearingFiscalYear(clearingFiscalYear);
            itmRepository.save(itm);

            FiOpenItem openItem = openItemRepository
                    .findByTenantIdAndRefFiscalYearAndRefEntryIdAndRefLineItemAndIsDeletedFalse(
                            tenantId, ref.getRefFiscalYear(), ref.getRefEntryId(), ref.getRefLineItem())
                    .orElseThrow(() -> new BusinessException("未清项不存在: 凭证行 "
                            + ref.getRefEntryId() + "-" + ref.getRefLineItem()));
            if (!"OPEN".equals(openItem.getClearingStatus())) {
                throw new BusinessException("未清项已清账: id=" + openItem.getId());
            }
            openItem.setClearingStatus("CLEARED");
            openItem.setClearingDate(LocalDate.now());
            openItem.setClearingDocFiscalYear(clearingFiscalYear);
            openItem.setClearingDocId(clearingDocId);
            openItemRepository.save(openItem);

            clearedIds.add(openItem.getId());
            totalAmount = totalAmount.add(openItem.getAmount());
            partnerId = openItem.getPartnerId();
            openItemType = openItem.getOpenItemType();
        }

        eventPublisher.publishEvent(new OpenItemClearedEvent(
                clearedIds, partnerId, openItemType, totalAmount, tenantId));
        log.info("[未清项] 清账完成: {} 项, 合计 {}", clearedIds.size(), totalAmount);
    }

    /**
     * 未清项明细列表 (清账操作页数据源)
     */
    public java.util.List<com.nexterp.business.finance.domain.model.FiOpenItem> listOpenItems(
            Long tenantId, String openItemType, Long partnerId) {
        return openItemRepository
                .findByTenantIdAndOpenItemTypeAndClearingStatusAndIsDeletedFalse(
                        tenantId, openItemType, "OPEN").stream()
                .filter(i -> partnerId == null || partnerId.equals(i.getPartnerId()))
                .toList();
    }

    /**
     * 账龄分析(四桶: 0-30 / 31-60 / 61-90 / 90+),按伙伴聚合
     */
    public List<Map<String, Object>> getAging(Long tenantId, String openItemType, LocalDate asOfDate) {
        LocalDate asOf = asOfDate != null ? asOfDate : LocalDate.now();
        List<FiOpenItem> openItems = openItemRepository
                .findByTenantIdAndOpenItemTypeAndClearingStatusAndIsDeletedFalse(
                        tenantId, openItemType, "OPEN");

        Map<Long, AgingBucket> byPartner = new HashMap<>();
        for (FiOpenItem item : openItems) {
            AgingBucket bucket = byPartner.computeIfAbsent(item.getPartnerId(),
                    pid -> new AgingBucket(pid));
            long days = ChronoUnit.DAYS.between(
                    item.getDueDate() != null ? item.getDueDate() : item.getDocumentDate(), asOf);
            bucket.add(days, item.getAmount());
        }

        return byPartner.values().stream().map(AgingBucket::toMap).toList();
    }

    private static class AgingBucket {
        final Long partnerId;
        BigDecimal b0_30 = BigDecimal.ZERO;
        BigDecimal b31_60 = BigDecimal.ZERO;
        BigDecimal b61_90 = BigDecimal.ZERO;
        BigDecimal b90plus = BigDecimal.ZERO;

        AgingBucket(Long partnerId) {
            this.partnerId = partnerId;
        }

        void add(long days, BigDecimal amount) {
            if (days <= 30) {
                b0_30 = b0_30.add(amount);
            } else if (days <= 60) {
                b31_60 = b31_60.add(amount);
            } else if (days <= 90) {
                b61_90 = b61_90.add(amount);
            } else {
                b90plus = b90plus.add(amount);
            }
        }

        Map<String, Object> toMap() {
            Map<String, Object> map = new HashMap<>();
            map.put("partnerId", partnerId);
            map.put("bucket0to30", b0_30);
            map.put("bucket31to60", b31_60);
            map.put("bucket61to90", b61_90);
            map.put("bucket90plus", b90plus);
            map.put("total", b0_30.add(b31_60).add(b61_90).add(b90plus));
            return map;
        }
    }
}
