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

/**
 * 控制范围主数据
 * CO 所有对象(成本中心/内部订单/获利段)的容器
 * 对标 SAP TKA01 (KOKRS/WAERS/ERKRS)
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "fi_controlling_area", uniqueConstraints = @UniqueConstraint(
        name = "uk_fi_controlling_area_tenant_code",
        columnNames = {"tenant_id", "controlling_area_code"}))
public class FiControllingArea extends TimeValidEntity {

    /**
     * 控制范围ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "controlling_area_code", length = 4, nullable = false)
    private String controllingAreaCode;

    @Column(name = "controlling_area_name", length = 100, nullable = false)
    private String controllingAreaName;

    @Column(name = "controlling_area_name_en", length = 100)
    private String controllingAreaNameEn;

    /**
     * 控制范围货币 (对标 TKA01.WAERS)
     */
    @Column(name = "currency_code", length = 3, nullable = false)
    private String currencyCode;

    /**
     * 经营范围 (对标 TKA01.ERKRS,获利分析容器)
     */
    @Column(name = "operating_concern", length = 10)
    private String operatingConcern;
}
