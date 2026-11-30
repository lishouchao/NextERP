package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiCompany;
import com.nexterp.business.finance.domain.repository.FiCompanyRepository;
import com.nexterp.business.finance.domain.repository.FiControllingAreaRepository;
import com.nexterp.business.finance.domain.repository.FiProfitCenterRepository;
import com.nexterp.shared.core.exception.BusinessException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * 组织主数据校验门面测试 (M0.5)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class FiOrgMasterValidationFacadeTest {

    @Mock
    private FiCompanyRepository companyRepository;

    @Mock
    private FiControllingAreaRepository controllingAreaRepository;

    @Mock
    private FiProfitCenterRepository profitCenterRepository;

    @InjectMocks
    private FiOrgMasterValidationFacade facade;

    @Test
    @DisplayName("校验公司代码 - 不存在抛异常")
    void testValidateCompanyCode_NotFound() {
        when(companyRepository.findByCompanyCodeAndTenantIdAndIsDeletedFalse("X999", 1L))
                .thenReturn(Optional.empty());

        BusinessException ex = assertThrows(BusinessException.class,
                () -> facade.validateCompanyCode("X999", 1L));
        assertTrue(ex.getMessage().contains("公司代码不存在"));
    }

    @Test
    @DisplayName("校验公司代码 - 存在但已过期抛异常")
    void testValidateCompanyCode_Expired() {
        FiCompany company = FiCompany.builder()
                .companyCode("1000")
                .companyName("测试公司")
                .currencyCode("CNY")
                .tenantId(1L)
                .build();
        company.setValidFrom(LocalDate.of(2024, 1, 1));
        company.setValidTo(LocalDate.of(2025, 12, 31));
        when(companyRepository.findByCompanyCodeAndTenantIdAndIsDeletedFalse("1000", 1L))
                .thenReturn(Optional.of(company));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> facade.validateCompanyCode("1000", 1L, LocalDate.of(2026, 6, 1)));
        assertTrue(ex.getMessage().contains("指定日期无效"));
    }

    @Test
    @DisplayName("校验公司代码 - 有效期内通过")
    void testValidateCompanyCode_Valid() {
        FiCompany company = FiCompany.builder()
                .companyCode("1000")
                .companyName("测试公司")
                .currencyCode("CNY")
                .tenantId(1L)
                .build();
        company.setValidFrom(LocalDate.of(2024, 1, 1));
        company.setValidTo(LocalDate.of(9999, 12, 31));
        when(companyRepository.findByCompanyCodeAndTenantIdAndIsDeletedFalse("1000", 1L))
                .thenReturn(Optional.of(company));

        assertDoesNotThrow(() -> facade.validateCompanyCode("1000", 1L, LocalDate.of(2026, 6, 1)));
    }

    @Test
    @DisplayName("校验利润中心 - 指定日期无有效段抛异常")
    void testValidateProfitCenter_NoValidSegment() {
        when(profitCenterRepository.findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
                1L, 10L, "P1000")).thenReturn(java.util.Collections.emptyList());

        BusinessException ex = assertThrows(BusinessException.class,
                () -> facade.validateProfitCenter("P1000", 10L, 1L, LocalDate.of(2026, 6, 1)));
        assertTrue(ex.getMessage().contains("无有效段"));
    }
}
