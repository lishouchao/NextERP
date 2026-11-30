package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiCompany;
import com.nexterp.business.finance.domain.model.FiControllingArea;
import com.nexterp.business.finance.domain.repository.FiChartOfAccountsRepository;
import com.nexterp.business.finance.domain.repository.FiCompanyRepository;
import com.nexterp.business.finance.domain.repository.FiControllingAreaRepository;
import com.nexterp.business.finance.event.FiCompanyCreatedEvent;
import com.nexterp.business.finance.event.FiCompanyDeletedEvent;
import com.nexterp.business.finance.event.FiCompanyUpdatedEvent;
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
 * 公司代码主数据服务
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FiCompanyService {

    private final FiCompanyRepository companyRepository;
    private final FiChartOfAccountsRepository chartOfAccountsRepository;
    private final FiControllingAreaRepository controllingAreaRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional(rollbackFor = Exception.class)
    public Long createCompany(FiCompany company) {
        if (companyRepository.existsByCompanyCodeAndTenantIdAndIsDeletedFalse(
                company.getCompanyCode(), company.getTenantId())) {
            throw new BusinessException("公司代码已存在: " + company.getCompanyCode());
        }

        if (company.getChartOfAccountsId() != null
                && !chartOfAccountsRepository.existsById(company.getChartOfAccountsId())) {
            throw new BusinessException("科目表不存在: id=" + company.getChartOfAccountsId());
        }

        if (company.getControllingAreaId() != null
                && !controllingAreaRepository.existsById(company.getControllingAreaId())) {
            throw new BusinessException("控制范围不存在: id=" + company.getControllingAreaId());
        }

        if (company.getValidFrom() == null) {
            company.setValidFrom(LocalDate.now());
        }

        FiCompany saved = companyRepository.save(company);
        eventPublisher.publishEvent(new FiCompanyCreatedEvent(
                saved.getId(), saved.getCompanyCode(), saved.getCompanyName(),
                saved.getCurrencyCode(), saved.getTenantId()));
        log.info("创建公司代码成功: companyCode={}, name={}", saved.getCompanyCode(), saved.getCompanyName());
        return saved.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    public FiCompany updateCompany(Long id, FiCompany company) {
        FiCompany existing = companyRepository.findById(id)
                .orElseThrow(() -> new BusinessException("公司代码不存在: id=" + id));

        if (company.getControllingAreaId() != null
                && !controllingAreaRepository.existsById(company.getControllingAreaId())) {
            throw new BusinessException("控制范围不存在: id=" + company.getControllingAreaId());
        }

        existing.setCompanyName(company.getCompanyName());
        existing.setCompanyNameEn(company.getCompanyNameEn());
        existing.setCurrencyCode(company.getCurrencyCode());
        existing.setChartOfAccountsId(company.getChartOfAccountsId());
        existing.setFiscalYearVariant(company.getFiscalYearVariant());
        existing.setControllingAreaId(company.getControllingAreaId());
        existing.setValidTo(company.getValidTo());

        FiCompany saved = companyRepository.save(existing);
        eventPublisher.publishEvent(new FiCompanyUpdatedEvent(
                saved.getId(), saved.getCompanyCode(), saved.getCompanyName(), saved.getTenantId()));
        log.info("更新公司代码成功: companyCode={}", saved.getCompanyCode());
        return saved;
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteCompany(Long id) {
        FiCompany company = companyRepository.findById(id)
                .orElseThrow(() -> new BusinessException("公司代码不存在: id=" + id));

        company.setIsDeleted(true);
        companyRepository.save(company);
        eventPublisher.publishEvent(new FiCompanyDeletedEvent(
                company.getId(), company.getCompanyCode(), company.getTenantId()));
        log.info("删除公司代码成功: companyCode={}", company.getCompanyCode());
    }

    public FiCompany getCompanyById(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new BusinessException("公司代码不存在: id=" + id));
    }

    public FiCompany getCompanyByCode(String companyCode, Long tenantId) {
        return companyRepository.findByCompanyCodeAndTenantIdAndIsDeletedFalse(companyCode, tenantId)
                .orElseThrow(() -> new BusinessException("公司代码不存在: " + companyCode));
    }

    public List<FiCompany> listValidCompaniesOn(Long tenantId, LocalDate date) {
        return companyRepository.findByTenantIdAndIsDeletedFalse(tenantId, Pageable.unpaged()).getContent()
                .stream().filter(c -> c.isValidOn(date)).toList();
    }

    public Page<FiCompany> listCompanies(Long tenantId, Pageable pageable) {
        return companyRepository.findByTenantIdAndIsDeletedFalse(tenantId, pageable);
    }
}
