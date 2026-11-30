package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiCompany;
import com.nexterp.business.finance.domain.model.FiControllingArea;
import com.nexterp.business.finance.domain.repository.FiChartOfAccountsRepository;
import com.nexterp.business.finance.domain.repository.FiCompanyRepository;
import com.nexterp.business.finance.domain.repository.FiControllingAreaRepository;
import com.nexterp.business.finance.event.FiCompanyCreatedEvent;
import com.nexterp.shared.core.exception.BusinessException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * 公司代码主数据服务测试 (M0.5)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class FiCompanyServiceTest {

    @Mock
    private FiCompanyRepository companyRepository;

    @Mock
    private FiChartOfAccountsRepository chartOfAccountsRepository;

    @Mock
    private FiControllingAreaRepository controllingAreaRepository;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private FiCompanyService companyService;

    private FiCompany buildCompany() {
        FiCompany company = FiCompany.builder()
                .companyCode("1000")
                .companyName("测试公司")
                .currencyCode("CNY")
                .tenantId(1L)
                .build();
        return company;
    }

    @Test
    @DisplayName("创建公司代码 - 成功并发布事件")
    void testCreateCompany_Success() {
        FiCompany company = buildCompany();
        when(companyRepository.existsByCompanyCodeAndTenantIdAndIsDeletedFalse("1000", 1L)).thenReturn(false);
        when(companyRepository.save(any(FiCompany.class))).thenAnswer(inv -> {
            FiCompany saved = inv.getArgument(0);
            saved.setId(100L);
            return saved;
        });

        Long id = companyService.createCompany(company);

        assertEquals(100L, id);
        ArgumentCaptor<Object> captor = ArgumentCaptor.forClass(Object.class);
        verify(eventPublisher).publishEvent(captor.capture());
        assertInstanceOf(FiCompanyCreatedEvent.class, captor.getValue());
        FiCompanyCreatedEvent event = (FiCompanyCreatedEvent) captor.getValue();
        assertEquals("1000", event.companyCode());
        assertEquals(1L, event.tenantId());
    }

    @Test
    @DisplayName("创建公司代码 - 重码拒绝")
    void testCreateCompany_DuplicateCode() {
        FiCompany company = buildCompany();
        when(companyRepository.existsByCompanyCodeAndTenantIdAndIsDeletedFalse("1000", 1L)).thenReturn(true);

        BusinessException ex = assertThrows(BusinessException.class,
                () -> companyService.createCompany(company));
        assertTrue(ex.getMessage().contains("公司代码已存在"));
        verify(eventPublisher, never()).publishEvent(any());
    }

    @Test
    @DisplayName("创建公司代码 - 科目表不存在拒绝")
    void testCreateCompany_ChartOfAccountsNotFound() {
        FiCompany company = buildCompany();
        company.setChartOfAccountsId(999L);
        when(companyRepository.existsByCompanyCodeAndTenantIdAndIsDeletedFalse("1000", 1L)).thenReturn(false);
        when(chartOfAccountsRepository.existsById(999L)).thenReturn(false);

        BusinessException ex = assertThrows(BusinessException.class,
                () -> companyService.createCompany(company));
        assertTrue(ex.getMessage().contains("科目表不存在"));
    }

    @Test
    @DisplayName("创建公司代码 - 控制范围不存在拒绝")
    void testCreateCompany_ControllingAreaNotFound() {
        FiCompany company = buildCompany();
        company.setControllingAreaId(888L);
        when(companyRepository.existsByCompanyCodeAndTenantIdAndIsDeletedFalse("1000", 1L)).thenReturn(false);
        when(controllingAreaRepository.existsById(888L)).thenReturn(false);

        BusinessException ex = assertThrows(BusinessException.class,
                () -> companyService.createCompany(company));
        assertTrue(ex.getMessage().contains("控制范围不存在"));
    }

    @Test
    @DisplayName("删除公司代码 - 软删并发布事件")
    void testDeleteCompany_SoftDelete() {
        FiCompany company = buildCompany();
        company.setId(100L);
        when(companyRepository.findById(100L)).thenReturn(Optional.of(company));

        companyService.deleteCompany(100L);

        assertTrue(company.getIsDeleted());
        verify(companyRepository).save(company);
        ArgumentCaptor<Object> captor = ArgumentCaptor.forClass(Object.class);
        verify(eventPublisher).publishEvent(captor.capture());
        assertInstanceOf(com.nexterp.business.finance.event.FiCompanyDeletedEvent.class, captor.getValue());
    }
}
