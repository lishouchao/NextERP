package com.nexterp.engine.pricing.domain.model;

import com.nexterp.shared.data.entity.TenantAwareEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 凭证定价快照
 * 对标 SAP KONV:定价结果逐行落表,快照行携带步骤号与来源条件记录,可复算
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sd_pricing_snapshot")
public class SdPricingSnapshot extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 单据类型: ORDER / BILLING
     */
    @Column(name = "hdr_type", length = 16, nullable = false)
    private String hdrType;

    /**
     * 单据头ID (订单/开票)
     */
    @Column(name = "hdr_id", nullable = false)
    private Long hdrId;

    /**
     * 单据行ID (行级定价)
     */
    @Column(name = "itm_id")
    private Long itmId;

    /**
     * 定价过程编码
     */
    @Column(name = "procedure_code", length = 8, nullable = false)
    private String procedureCode;

    /**
     * 步骤号 (对标 KONV.STUNR)
     */
    @Column(name = "step_no", nullable = false)
    private Integer stepNo;

    /**
     * 条件类型编码
     */
    @Column(name = "condition_type_code", length = 8, nullable = false)
    private String conditionTypeCode;

    /**
     * 条件值 (对标 KONV.KWERT)
     */
    @Column(name = "condition_value", precision = 19, scale = 2, nullable = false)
    private BigDecimal conditionValue;

    /**
     * 计算基值 (对标 KONV.KAWRT)
     */
    @Column(name = "calc_base", precision = 19, scale = 2)
    private BigDecimal calcBase;

    /**
     * 计算类型 (A/B/C)
     */
    @Column(name = "calculation_type", length = 1)
    private String calculationType;

    /**
     * 百分比/单价
     */
    @Column(name = "rate", precision = 19, scale = 6)
    private BigDecimal rate;

    /**
     * 币种
     */
    @Column(name = "currency", length = 3)
    private String currency;

    /**
     * 统计项 (不进净额)
     */
    @Column(name = "is_statistical", nullable = false)
    @Builder.Default
    private Boolean isStatistical = false;

    /**
     * 来源条件记录ID (回链 sd_condition.id,复算依据)
     */
    @Column(name = "source_condition_record_id")
    private Long sourceConditionRecordId;

    /**
     * 定价日期
     */
    @Column(name = "pricing_date", nullable = false)
    private LocalDate pricingDate;
}
