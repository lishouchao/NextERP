package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiControllingArea;
import com.nexterp.business.finance.domain.repository.FiControllingAreaRepository;
import com.nexterp.business.finance.event.FiControllingAreaCreatedEvent;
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
 * 控制范围主数据服务测试 (M0.5)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class FiControllingAreaServiceTest {

    @Mock
    private FiControllingAreaRepository controllingAreaRepository;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private FiControllingAreaService controllingAreaService;

    private FiControllingArea buildArea() {
        FiControllingArea area = FiControllingArea.builder()
                .controllingAreaCode("A000")
                .controllingAreaName("测试控制范围")
                .currencyCode("CNY")
                .tenantId(1L)
                .build();
        return area;
    }

    @Test
    @DisplayName("创建控制范围 - 成功并发布事件")
    void testCreateControllingArea_Success() {
        FiControllingArea area = buildArea();
        when(controllingAreaRepository.existsByControllingAreaCodeAndTenantIdAndIsDeletedFalse("A000", 1L))
                .thenReturn(false);
        when(controllingAreaRepository.save(any(FiControllingArea.class))).thenAnswer(inv -> {
            FiControllingArea saved = inv.getArgument(0);
            saved.setId(300L);
            return saved;
        });

        Long id = controllingAreaService.createControllingArea(area);

        assertEquals(300L, id);
        ArgumentCaptor<Object> captor = ArgumentCaptor.forClass(Object.class);
        verify(eventPublisher).publishEvent(captor.capture());
        assertInstanceOf(FiControllingAreaCreatedEvent.class, captor.getValue());
    }

    @Test
    @DisplayName("创建控制范围 - 重码拒绝")
    void testCreateControllingArea_DuplicateCode() {
        FiControllingArea area = buildArea();
        when(controllingAreaRepository.existsByControllingAreaCodeAndTenantIdAndIsDeletedFalse("A000", 1L))
                .thenReturn(true);

        BusinessException ex = assertThrows(BusinessException.class,
                () -> controllingAreaService.createControllingArea(area));
        assertTrue(ex.getMessage().contains("控制范围已存在"));
        verify(eventPublisher, never()).publishEvent(any());
    }

    @Test
    @DisplayName("按编码取控制范围 - 不存在抛异常")
    void testGetControllingAreaByCode_NotFound() {
        when(controllingAreaRepository.findByControllingAreaCodeAndTenantIdAndIsDeletedFalse("X999", 1L))
                .thenReturn(Optional.empty());

        BusinessException ex = assertThrows(BusinessException.class,
                () -> controllingAreaService.getControllingAreaByCode("X999", 1L));
        assertTrue(ex.getMessage().contains("控制范围不存在"));
    }
}
