package com.nexterp.business.finance.domain.model;

import com.nexterp.shared.data.entity.TimeValidEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

/**
 * 利润中心主数据
 * 对标 SAP CEPC (PRCTR/KOKRS/DATBI 日期段范式 + NPRCTR 后继利润中心)
 * 主键不含日期,同一编码可存在多段有效期记录
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "fi_profit_center", uniqueConstraints = @UniqueConstraint(
        name = "uk_fi_profit_center_tenant_area_code_from",
        columnNames = {"tenant_id", "controlling_area_id", "profit_center_code", "valid_from"}))
public class FiProfitCenter extends TimeValidEntity {

    /**
     * 利润中心ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "profit_center_code", length = 10, nullable = false)
    private String profitCenterCode;

    @Column(name = "profit_center_name", length = 100, nullable = false)
    private String profitCenterName;

    @Column(name = "profit_center_name_en", length = 100)
    private String profitCenterNameEn;

    /**
     * 所属控制范围 (对标 CEPC.KOKRS)
     */
    @Column(name = "controlling_area_id", nullable = false)
    private Long controllingAreaId;

    /**
     * 后继利润中心 (对标 CEPC.NPRCTR,过期时指向的新编码)
     */
    @Column(name = "successor_profit_center_code", length = 10)
    private String successorProfitCenterCode;

    /**
     * 创建新段 (继承旧段信息,validFrom 为新段起点)
     */
    public FiProfitCenter newSegment(LocalDate validFrom) {
        FiProfitCenter segment = FiProfitCenter.builder()
                .profitCenterCode(this.profitCenterCode)
                .profitCenterName(this.profitCenterName)
                .profitCenterNameEn(this.profitCenterNameEn)
                .controllingAreaId(this.controllingAreaId)
                .successorProfitCenterCode(this.successorProfitCenterCode)
                .tenantId(this.getTenantId())
                .build();
        segment.setValidFrom(validFrom);
        return segment;
    }
}
