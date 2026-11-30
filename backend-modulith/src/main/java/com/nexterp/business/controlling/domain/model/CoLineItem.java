package com.nexterp.business.controlling.domain.model;

import com.nexterp.shared.data.entity.TenantAwareEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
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
 * CO 行项目 (对标 SAP COEP 窄版)
 * 统一对象号 + 业务交易 + 值类型;CO 一切动作落同一张表
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "co_line_item", indexes = {
        @Index(name = "idx_co_line_item_obj", columnList = "tenant_id, obj_nr, fiscal_year"),
        @Index(name = "idx_co_line_item_parobj", columnList = "tenant_id, par_obj_code, fiscal_year"),
        @Index(name = "idx_co_line_item_txn", columnList = "tenant_id, business_transaction, fiscal_year")})
public class CoLineItem extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fiscal_year", nullable = false)
    private Integer fiscalYear;

    @Column(name = "period")
    private Integer period;

    @Column(name = "posting_date", nullable = false)
    private LocalDate postingDate;

    /**
     * 统一对象号 (类型前缀/编码: CC/1000 成本中心、OR/0000123 内部订单、PO/xxx 生产订单)
     */
    @Column(name = "obj_nr", length = 22, nullable = false)
    private String objNr;

    /**
     * 业务交易: ORDD 订单实际 / SETL 结算 (后续 RKL 分摊)
     */
    @Column(name = "business_transaction", length = 4, nullable = false)
    private String businessTransaction;

    /**
     * 值类型: ACT 实际 / PLN 计划 / SET 结算
     */
    @Column(name = "value_type", length = 3, nullable = false)
    private String valueType;

    @Column(name = "cost_element_id")
    private Long costElementId;

    @Column(name = "cost_element_code", length = 10)
    private String costElementCode;

    @Column(name = "amount", precision = 19, scale = 2, nullable = false)
    private BigDecimal amount;

    /**
     * 借贷: D/C
     */
    @Column(name = "debit_credit", length = 1, nullable = false)
    private String debitCredit;

    /**
     * 对手对象类型 (CC/OR/PO/GL)
     */
    @Column(name = "par_obj_type", length = 4)
    private String parObjType;

    /**
     * 对手对象编码
     */
    @Column(name = "par_obj_code", length = 22)
    private String parObjCode;

    /**
     * 来源引用类型 (IO 内部订单 / JE 凭证)
     */
    @Column(name = "source_ref_type", length = 10)
    private String sourceRefType;

    @Column(name = "source_ref_id")
    private Long sourceRefId;
}
