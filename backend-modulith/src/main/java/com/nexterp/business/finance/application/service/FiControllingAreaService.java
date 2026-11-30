package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiControllingArea;
import com.nexterp.business.finance.domain.repository.FiControllingAreaRepository;
import com.nexterp.business.finance.event.FiControllingAreaCreatedEvent;
import com.nexterp.business.finance.event.FiControllingAreaDeletedEvent;
import com.nexterp.business.finance.event.FiControllingAreaUpdatedEvent;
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
 * 控制范围主数据服务
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FiControllingAreaService {

    private final FiControllingAreaRepository controllingAreaRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional(rollbackFor = Exception.class)
    public Long createControllingArea(FiControllingArea area) {
        if (controllingAreaRepository.existsByControllingAreaCodeAndTenantIdAndIsDeletedFalse(
                area.getControllingAreaCode(), area.getTenantId())) {
            throw new BusinessException("控制范围已存在: " + area.getControllingAreaCode());
        }

        if (area.getValidFrom() == null) {
            area.setValidFrom(LocalDate.now());
        }

        FiControllingArea saved = controllingAreaRepository.save(area);
        eventPublisher.publishEvent(new FiControllingAreaCreatedEvent(
                saved.getId(), saved.getControllingAreaCode(), saved.getControllingAreaName(),
                saved.getTenantId()));
        log.info("创建控制范围成功: controllingAreaCode={}, name={}",
                saved.getControllingAreaCode(), saved.getControllingAreaName());
        return saved.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    public FiControllingArea updateControllingArea(Long id, FiControllingArea area) {
        FiControllingArea existing = controllingAreaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("控制范围不存在: id=" + id));

        existing.setControllingAreaName(area.getControllingAreaName());
        existing.setControllingAreaNameEn(area.getControllingAreaNameEn());
        existing.setCurrencyCode(area.getCurrencyCode());
        existing.setOperatingConcern(area.getOperatingConcern());
        existing.setValidTo(area.getValidTo());

        FiControllingArea saved = controllingAreaRepository.save(existing);
        eventPublisher.publishEvent(new FiControllingAreaUpdatedEvent(
                saved.getId(), saved.getControllingAreaCode(), saved.getControllingAreaName(),
                saved.getTenantId()));
        log.info("更新控制范围成功: controllingAreaCode={}", saved.getControllingAreaCode());
        return saved;
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteControllingArea(Long id) {
        FiControllingArea area = controllingAreaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("控制范围不存在: id=" + id));

        area.setIsDeleted(true);
        controllingAreaRepository.save(area);
        eventPublisher.publishEvent(new FiControllingAreaDeletedEvent(
                area.getId(), area.getControllingAreaCode(), area.getTenantId()));
        log.info("删除控制范围成功: controllingAreaCode={}", area.getControllingAreaCode());
    }

    public FiControllingArea getControllingAreaById(Long id) {
        return controllingAreaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("控制范围不存在: id=" + id));
    }

    public FiControllingArea getControllingAreaByCode(String controllingAreaCode, Long tenantId) {
        return controllingAreaRepository
                .findByControllingAreaCodeAndTenantIdAndIsDeletedFalse(controllingAreaCode, tenantId)
                .orElseThrow(() -> new BusinessException("控制范围不存在: " + controllingAreaCode));
    }

    public List<FiControllingArea> listValidControllingAreasOn(Long tenantId, LocalDate date) {
        return controllingAreaRepository.findByTenantIdAndIsDeletedFalse(tenantId, Pageable.unpaged()).getContent()
                .stream().filter(a -> a.isValidOn(date)).toList();
    }

    public Page<FiControllingArea> listControllingAreas(Long tenantId, Pageable pageable) {
        return controllingAreaRepository.findByTenantIdAndIsDeletedFalse(tenantId, pageable);
    }
}
