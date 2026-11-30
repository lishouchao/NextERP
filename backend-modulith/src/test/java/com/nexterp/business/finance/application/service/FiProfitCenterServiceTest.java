package com.nexterp.business.finance.application.service;

import com.nexterp.business.finance.domain.model.FiProfitCenter;
import com.nexterp.business.finance.domain.repository.FiControllingAreaRepository;
import com.nexterp.business.finance.domain.repository.FiProfitCenterRepository;
import com.nexterp.business.finance.event.FiProfitCenterCreatedEvent;
import com.nexterp.shared.core.exception.BusinessException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * 利润中心主数据服务测试 (M0.5 重点:DATBI 段重叠校验)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class FiProfitCenterServiceTest {

    @Mock
    private FiProfitCenterRepository profitCenterRepository;

    @Mock
    private FiControllingAreaRepository controllingAreaRepository;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private FiProfitCenterService profitCenterService;

    private FiProfitCenter buildProfitCenter(LocalDate from, LocalDate to) {
        FiProfitCenter pc = FiProfitCenter.builder()
                .profitCenterCode("P1000")
                .profitCenterName("销售利润中心")
                .controllingAreaId(10L)
                .tenantId(1L)
                .build();
        pc.setValidFrom(from);
        pc.setValidTo(to);
        return pc;
    }

    @Test
    @DisplayName("创建利润中心 - 成功并发布事件")
    void testCreateProfitCenter_Success() {
        FiProfitCenter pc = buildProfitCenter(LocalDate.of(2026, 1, 1), LocalDate.of(9999, 12, 31));
        when(controllingAreaRepository.existsById(10L)).thenReturn(true);
        when(profitCenterRepository.findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
                1L, 10L, "P1000")).thenReturn(Collections.emptyList());
        when(profitCenterRepository.save(any(FiProfitCenter.class))).thenAnswer(inv -> {
            FiProfitCenter saved = inv.getArgument(0);
            saved.setId(200L);
            return saved;
        });

        Long id = profitCenterService.createProfitCenter(pc);

        assertEquals(200L, id);
        ArgumentCaptor<Object> captor = ArgumentCaptor.forClass(Object.class);
        verify(eventPublisher).publishEvent(captor.capture());
        assertInstanceOf(FiProfitCenterCreatedEvent.class, captor.getValue());
    }

    @Test
    @DisplayName("创建利润中心 - 缺控制范围拒绝")
    void testCreateProfitCenter_NoControllingArea() {
        FiProfitCenter pc = buildProfitCenter(LocalDate.now(), LocalDate.of(9999, 12, 31));
        pc.setControllingAreaId(null);

        BusinessException ex = assertThrows(BusinessException.class,
                () -> profitCenterService.createProfitCenter(pc));
        assertTrue(ex.getMessage().contains("必须指定控制范围"));
    }

    @Test
    @DisplayName("创建利润中心 - 与存量段重叠拒绝 (DATBI 段校验)")
    void testCreateProfitCenter_SegmentOverlap() {
        FiProfitCenter existing = buildProfitCenter(LocalDate.of(2025, 1, 1), LocalDate.of(2026, 12, 31));
        existing.setId(101L);

        FiProfitCenter pc = buildProfitCenter(LocalDate.of(2026, 6, 1), LocalDate.of(9999, 12, 31));

        when(controllingAreaRepository.existsById(10L)).thenReturn(true);
        when(profitCenterRepository.findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
                1L, 10L, "P1000")).thenReturn(List.of(existing));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> profitCenterService.createProfitCenter(pc));
        assertTrue(ex.getMessage().contains("有效期与存量段重叠"));
        verify(profitCenterRepository, never()).save(any());
    }

    @Test
    @DisplayName("创建利润中心 - 相邻段不重叠可创建")
    void testCreateProfitCenter_AdjacentSegmentAllowed() {
        FiProfitCenter existing = buildProfitCenter(LocalDate.of(2025, 1, 1), LocalDate.of(2025, 12, 31));
        existing.setId(101L);

        FiProfitCenter pc = buildProfitCenter(LocalDate.of(2026, 1, 1), LocalDate.of(9999, 12, 31));

        when(controllingAreaRepository.existsById(10L)).thenReturn(true);
        when(profitCenterRepository.findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
                1L, 10L, "P1000")).thenReturn(List.of(existing));
        when(profitCenterRepository.save(any(FiProfitCenter.class))).thenAnswer(inv -> {
            FiProfitCenter saved = inv.getArgument(0);
            saved.setId(201L);
            return saved;
        });

        Long id = profitCenterService.createProfitCenter(pc);
        assertEquals(201L, id);
    }

    @Test
    @DisplayName("按日期取有效段 - 命中")
    void testGetProfitCenterValidOn() {
        FiProfitCenter segment = buildProfitCenter(LocalDate.of(2026, 1, 1), LocalDate.of(9999, 12, 31));
        when(profitCenterRepository.findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
                1L, 10L, "P1000")).thenReturn(List.of(segment));

        FiProfitCenter result = profitCenterService.getProfitCenterValidOn("P1000", 10L, 1L,
                LocalDate.of(2026, 6, 15));
        assertEquals("P1000", result.getProfitCenterCode());
    }

    @Test
    @DisplayName("按日期取有效段 - 无有效段抛异常")
    void testGetProfitCenterValidOn_NoValidSegment() {
        FiProfitCenter segment = buildProfitCenter(LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31));
        when(profitCenterRepository.findByTenantIdAndControllingAreaIdAndProfitCenterCodeAndIsDeletedFalse(
                1L, 10L, "P1000")).thenReturn(List.of(segment));

        BusinessException ex = assertThrows(BusinessException.class,
                () -> profitCenterService.getProfitCenterValidOn("P1000", 10L, 1L,
                        LocalDate.of(2026, 6, 15)));
        assertTrue(ex.getMessage().contains("无有效段"));
    }
}
