package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiProfitCenter;
import com.nexterp.business.finance.domain.repository.FiControllingAreaRepository;
import com.nexterp.business.finance.domain.repository.FiProfitCenterRepository;
import com.nexterp.business.finance.event.FiProfitCenterCreatedEvent;
import com.nexterp.business.finance.event.FiProfitCenterDeletedEvent;
import com.nexterp.business.finance.event.FiProfitCenterUpdatedEvent;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * 利润中心主数据服务
 * CEPC DATBI 段范式:同一编码可存在多段有效期记录,新段不得与存量段重叠
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FiProfitCenterService {

    private final FiProfitCenterRepository profitCenterRepository;
    private final FiControllingAreaRepository controllingAreaRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional(rollbackFor = Exception.class)
    public Long createProfitCenter(FiProfitCenter profitCenter) {
        if (profitCenter.getControllingAreaId() == null) {
            throw new BusinessException("利润中心必须指定控制范围");
        }
        if (!controllingAreaRepository.existsById(profitCenter.getControllingAreaId())) {
            throw new BusinessException("控制范围不存在: id=" + profitCenter.getControllingAreaId());
        }

        List<FiProfitCenter> existingSegments = profitCenterRepository
                .findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
                        profitCenter.getTenantId(), profitCenter.getControllingAreaId(),
                        profitCenter.getProfitCenterCode());
        for (FiProfitCenter segment : existingSegments) {
            if (segment.overlaps(profitCenter.getValidFrom(), profitCenter.getValidTo())) {
                throw new BusinessException("利润中心有效期与存量段重叠: " + profitCenter.getProfitCenterCode()
                        + " 存量段 " + segment.getValidFrom() + "~" + segment.getValidTo());
            }
        }

        if (profitCenter.getValidFrom() == null) {
            profitCenter.setValidFrom(LocalDate.now());
        }

        FiProfitCenter saved = profitCenterRepository.save(profitCenter);
        eventPublisher.publishEvent(new FiProfitCenterCreatedEvent(
                saved.getId(), saved.getProfitCenterCode(), saved.getProfitCenterName(),
                saved.getControllingAreaId(), saved.getValidFrom(), saved.getValidTo(),
                saved.getTenantId()));
        log.info("创建利润中心成功: profitCenterCode={}, name={}, validFrom={}",
                saved.getProfitCenterCode(), saved.getProfitCenterName(), saved.getValidFrom());
        return saved.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    public FiProfitCenter updateProfitCenter(Long id, FiProfitCenter profitCenter) {
        FiProfitCenter existing = profitCenterRepository.findById(id)
                .orElseThrow(() -> new BusinessException("利润中心不存在: id=" + id));

        existing.setProfitCenterName(profitCenter.getProfitCenterName());
        existing.setProfitCenterNameEn(profitCenter.getProfitCenterNameEn());
        existing.setSuccessorProfitCenterCode(profitCenter.getSuccessorProfitCenterCode());
        existing.setValidTo(profitCenter.getValidTo());

        FiProfitCenter saved = profitCenterRepository.save(existing);
        eventPublisher.publishEvent(new FiProfitCenterUpdatedEvent(
                saved.getId(), saved.getProfitCenterCode(), saved.getProfitCenterName(),
                saved.getValidFrom(), saved.getValidTo(), saved.getTenantId()));
        log.info("更新利润中心成功: profitCenterCode={}", saved.getProfitCenterCode());
        return saved;
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteProfitCenter(Long id) {
        FiProfitCenter profitCenter = profitCenterRepository.findById(id)
                .orElseThrow(() -> new BusinessException("利润中心不存在: id=" + id));

        profitCenter.setIsDeleted(true);
        profitCenterRepository.save(profitCenter);
        eventPublisher.publishEvent(new FiProfitCenterDeletedEvent(
                profitCenter.getId(), profitCenter.getProfitCenterCode(), profitCenter.getTenantId()));
        log.info("删除利润中心成功: profitCenterCode={}", profitCenter.getProfitCenterCode());
    }

    public FiProfitCenter getProfitCenterById(Long id) {
        return profitCenterRepository.findById(id)
                .orElseThrow(() -> new BusinessException("利润中心不存在: id=" + id));
    }

    /**
     * 按编码取最新段(有效期最近开始的段)
     */
    public FiProfitCenter getLatestProfitCenter(String profitCenterCode, Long controllingAreaId, Long tenantId) {
        return profitCenterRepository
                .findFirstByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalseOrderByValidFromDesc(
                        tenantId, controllingAreaId, profitCenterCode)
                .orElseThrow(() -> new BusinessException("利润中心不存在: " + profitCenterCode));
    }

    /**
     * 取指定日期有效的段
     */
    public FiProfitCenter getProfitCenterValidOn(String profitCenterCode, Long controllingAreaId,
                                                 Long tenantId, LocalDate date) {
        return profitCenterRepository
                .findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
                        tenantId, controllingAreaId, profitCenterCode)
                .stream()
                .filter(pc -> pc.isValidOn(date))
                .findFirst()
                .orElseThrow(() -> new BusinessException("利润中心在指定日期无有效段: " + profitCenterCode
                        + " date=" + date));
    }

    public List<FiProfitCenter> listProfitCenterSegments(String profitCenterCode, Long controllingAreaId,
                                                         Long tenantId) {
        return profitCenterRepository
                .findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
                        tenantId, controllingAreaId, profitCenterCode);
    }

    public Page<FiProfitCenter> listProfitCenters(Long tenantId, Pageable pageable) {
        return profitCenterRepository.findByTenantIdAndIsDeletedFalse(tenantId, pageable);
    }
}
