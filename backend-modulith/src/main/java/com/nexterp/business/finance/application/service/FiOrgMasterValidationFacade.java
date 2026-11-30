package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiCompany;
import com.nexterp.business.finance.domain.model.FiControllingArea;
import com.nexterp.business.finance.domain.model.FiProfitCenter;
import com.nexterp.business.finance.domain.repository.FiCompanyRepository;
import com.nexterp.business.finance.domain.repository.FiControllingAreaRepository;
import com.nexterp.business.finance.domain.repository.FiProfitCenterRepository;
import com.nexterp.shared.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

/**
 * 组织主数据校验门面
 * 供其他模块(controlling/supply 等)校验组织主数据,避免直接 import finance.domain.model
 * 校验规则:存在 + 未删 + 指定日期在有效期内
 *
 * @author NextERP
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FiOrgMasterValidationFacade {

    private final FiCompanyRepository companyRepository;
    private final FiControllingAreaRepository controllingAreaRepository;
    private final FiProfitCenterRepository profitCenterRepository;

    /**
     * 校验公司代码存在且有效
     *
     * @param companyCode 公司代码
     * @param tenantId    租户
     * @throws BusinessException 公司代码无效时抛出
     */
    public void validateCompanyCode(String companyCode, Long tenantId) {
        validateCompanyCode(companyCode, tenantId, LocalDate.now());
    }

    /**
     * 校验公司代码存在且在指定日期有效
     */
    public void validateCompanyCode(String companyCode, Long tenantId, LocalDate date) {
        Optional<FiCompany> company = companyRepository
                .findByCompanyCodeAndTenantIdAndIsDeletedFalse(companyCode, tenantId);
        if (company.isEmpty()) {
            throw new BusinessException("公司代码不存在: " + companyCode);
        }
        if (!company.get().isValidOn(date)) {
            throw new BusinessException("公司代码在指定日期无效: " + companyCode
                    + " 有效期 " + company.get().getValidFrom() + "~" + company.get().getValidTo());
        }
    }

    /**
     * 校验控制范围存在且在指定日期有效
     */
    public void validateControllingArea(String controllingAreaCode, Long tenantId, LocalDate date) {
        Optional<FiControllingArea> area = controllingAreaRepository
                .findByControllingAreaCodeAndTenantIdAndIsDeletedFalse(controllingAreaCode, tenantId);
        if (area.isEmpty()) {
            throw new BusinessException("控制范围不存在: " + controllingAreaCode);
        }
        if (!area.get().isValidOn(date)) {
            throw new BusinessException("控制范围在指定日期无效: " + controllingAreaCode
                    + " 有效期 " + area.get().getValidFrom() + "~" + area.get().getValidTo());
        }
    }

    /**
     * 校验利润中心存在且在指定日期有效
     *
     * @param profitCenterCode 利润中心编码
     * @param controllingAreaId 控制范围ID
     * @param tenantId          租户
     * @param date              校验日期
     */
    public void validateProfitCenter(String profitCenterCode, Long controllingAreaId,
                                     Long tenantId, LocalDate date) {
        Optional<FiProfitCenter> profitCenter = profitCenterRepository
                .findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
                        tenantId, controllingAreaId, profitCenterCode)
                .stream()
                .filter(pc -> pc.isValidOn(date))
                .findFirst();
        if (profitCenter.isEmpty()) {
            throw new BusinessException("利润中心在指定日期无有效段: " + profitCenterCode + " date=" + date);
        }
    }

    /**
     * 公司代码快捷存在性判断(不抛异常)
     */
    public boolean isCompanyValid(String companyCode, Long tenantId) {
        return companyRepository.findByCompanyCodeAndTenantIdAndIsDeletedFalse(companyCode, tenantId)
                .map(c -> c.isCurrentlyValid())
                .orElse(false);
    }
}
