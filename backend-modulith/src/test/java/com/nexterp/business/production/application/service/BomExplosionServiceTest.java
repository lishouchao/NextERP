package com.nexterp.business.production.application.service;

import com.nexterp.business.production.domain.model.ProBom;
import com.nexterp.business.production.domain.model.ProBomDetail;
import com.nexterp.business.production.domain.repository.ProBomDetailRepository;
import com.nexterp.business.production.domain.repository.ProBomRepository;
import com.nexterp.business.production.dto.BomNode;
import com.nexterp.shared.core.exception.BusinessException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

/**
 * BOM 展开器测试 (E2,首补 PP 测试空白)
 *
 * @author NextERP
 */
@ExtendWith(MockitoExtension.class)
class BomExplosionServiceTest {

    @Mock
    private ProBomRepository bomRepository;

    @Mock
    private ProBomDetailRepository bomDetailRepository;

    @InjectMocks
    private BomExplosionService explosionService;

    private ProBom bom(Long id, Long productId, String code) {
        ProBom bom = ProBom.builder()
                .bomCode(code)
                .productId(productId)
                .status(1)
                .build();
        bom.setId(id);
        bom.setEffectiveDate(LocalDate.of(2000, 1, 1));
        bom.setExpiryDate(LocalDate.of(9999, 12, 31));
        return bom;
    }

    private ProBomDetail detail(Long id, Long bomId, int lineNo, int componentType,
                                Long componentId, String componentCode,
                                String quantity, String scrapRate) {
        ProBomDetail d = ProBomDetail.builder()
                .lineNo(lineNo)
                .componentType(componentType)
                .componentId(componentId)
                .componentCode(componentCode)
                .quantity(new BigDecimal(quantity))
                .build();
        d.setId(id);
        if (scrapRate != null) {
            d.setScrapRate(new BigDecimal(scrapRate));
        }
        return d;
    }

    @Test
    @DisplayName("展开 - 单层组件数量与废品放大")
    void testExplode_SingleLevelWithScrap() {
        ProBom root = bom(1L, 999L, "BOM-P");
        when(bomRepository.findById(1L)).thenReturn(Optional.of(root));
        when(bomDetailRepository.findByBomIdOrderByLineNo(1L)).thenReturn(List.of(
                detail(11L, 1L, 10, 1, 100L, "M100", "2", "10")));

        List<BomNode> nodes = explosionService.explode(999L, new BigDecimal("10"),
                LocalDate.now(), 1L, 1L);

        assertEquals(1, nodes.size());
        // 10 × 2 × (1+10%) = 22
        assertEquals(0, nodes.get(0).getCumulativeQty().compareTo(new BigDecimal("22")));
        assertEquals(100L, nodes.get(0).getMaterialId());
    }

    @Test
    @DisplayName("展开 - 经虚拟件递归复合数量(两层)")
    void testExplode_RecursiveQty() {
        ProBom root = bom(1L, 999L, "BOM-P");
        ProBom sub = bom(2L, 100L, "BOM-SUB");
        when(bomRepository.findById(1L)).thenReturn(Optional.of(root));
        // 层1 组件 M100 为虚拟件(数量 3),穿透其子 BOM
        when(bomDetailRepository.findByBomIdOrderByLineNo(1L)).thenReturn(List.of(
                detail(11L, 1L, 10, 2, 100L, "M100", "3", null)));
        when(bomRepository.findByProductIdAndTenantIdAndIsDeletedFalse(100L, 1L))
                .thenReturn(List.of(sub));
        when(bomDetailRepository.findByBomIdOrderByLineNo(2L)).thenReturn(List.of(
                detail(21L, 2L, 10, 1, 200L, "M200", "2", null)));

        List<BomNode> nodes = explosionService.explode(999L, new BigDecimal("10"),
                LocalDate.now(), 1L, 1L);

        // 虚拟件穿透后仅子件:M200 = 10 × 3 × 2 = 60
        assertEquals(1, nodes.size());
        assertEquals(200L, nodes.get(0).getMaterialId());
        assertEquals(0, nodes.get(0).getCumulativeQty().compareTo(new BigDecimal("60")));
    }

    @Test
    @DisplayName("展开 - 虚拟件穿透不出节点")
    void testExplode_PhantomPassThrough() {
        ProBom root = bom(1L, 999L, "BOM-P");
        ProBom phantomBom = bom(2L, 800L, "BOM-PH");
        when(bomRepository.findById(1L)).thenReturn(Optional.of(root));
        when(bomDetailRepository.findByBomIdOrderByLineNo(1L)).thenReturn(List.of(
                detail(11L, 1L, 10, 2, 800L, "PHANTOM", "1", null)));
        when(bomRepository.findByProductIdAndTenantIdAndIsDeletedFalse(800L, 1L))
                .thenReturn(List.of(phantomBom));
        when(bomDetailRepository.findByBomIdOrderByLineNo(2L)).thenReturn(List.of(
                detail(21L, 2L, 10, 1, 200L, "M200", "5", null)));

        List<BomNode> nodes = explosionService.explode(999L, new BigDecimal("10"),
                LocalDate.now(), 1L, 1L);

        // 虚拟件自身不出节点,只出其子件
        assertEquals(1, nodes.size());
        assertEquals(200L, nodes.get(0).getMaterialId());
        assertEquals(0, nodes.get(0).getCumulativeQty().compareTo(new BigDecimal("50")));
    }

    @Test
    @DisplayName("展开 - 替代组取首行")
    void testExplode_SubstituteFirstLine() {
        ProBom root = bom(1L, 999L, "BOM-P");
        ProBomDetail primary = detail(11L, 1L, 10, 1, 100L, "M100", "2", null);
        primary.setSubstituteGroup("SG1");
        ProBomDetail alt = detail(12L, 1L, 20, 3, 101L, "M101", "2", null);
        alt.setSubstituteGroup("SG1");
        when(bomRepository.findById(1L)).thenReturn(Optional.of(root));
        when(bomDetailRepository.findByBomIdOrderByLineNo(1L)).thenReturn(List.of(primary, alt));

        List<BomNode> nodes = explosionService.explode(999L, BigDecimal.ONE,
                LocalDate.now(), 1L, 1L);

        // 组内只出首行
        assertEquals(1, nodes.size());
        assertEquals(100L, nodes.get(0).getMaterialId());
    }

    @Test
    @DisplayName("展开 - 环检测触发(虚拟件成环)")
    void testExplode_CycleDetection() {
        ProBom root = bom(1L, 999L, "BOM-A");
        // root 虚拟件组件又指回 root 的产品 → 穿透时环
        when(bomRepository.findById(1L)).thenReturn(Optional.of(root));
        when(bomDetailRepository.findByBomIdOrderByLineNo(1L)).thenReturn(List.of(
                detail(11L, 1L, 10, 2, 999L, "LOOP", "1", null)));
        when(bomRepository.findByProductIdAndTenantIdAndIsDeletedFalse(anyLong(), anyLong()))
                .thenReturn(List.of(root));

        assertThrows(BusinessException.class,
                () -> explosionService.explode(999L, BigDecimal.ONE, LocalDate.now(), 1L, 1L));
    }
}
