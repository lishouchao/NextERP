package com.nexterp.business.finance.domain.model;

import com.nexterp.shared.data.entity.TenantAwareEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * AR/AP 未清项 (对标 SAP BSID/BSIK)
 * 凭证行三键引用(不复制整行);amount 单列冗余供账龄聚合
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "fi_open_item",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_fi_open_item_ref",
                columnNames = {"tenant_id", "ref_fiscal_year", "ref_entry_id", "ref_line_item"}),
        indexes = @Index(name = "idx_fi_open_item_aging",
                columnList = "tenant_id, partner_id, clearing_status, due_date"))
public class FiOpenItem extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 类型: AR / AP
     */
    @Column(name = "open_item_type", length = 2, nullable = false)
    private String openItemType;

    @Column(name = "partner_id")
    private Long partnerId;

    @Column(name = "partner_code", length = 20)
    private String partnerCode;

    @Column(name = "company_code", length = 4, nullable = false)
    private String companyCode;

    @Column(name = "currency_code", length = 3)
    private String currencyCode;

    /**
     * 金额 (单列冗余,与凭证行同事务写入)
     */
    @Column(name = "amount", precision = 19, scale = 2, nullable = false)
    private BigDecimal amount;

    /**
     * 来源凭证行三键引用
     */
    @Column(name = "ref_fiscal_year", nullable = false)
    private Integer refFiscalYear;

    @Column(name = "ref_entry_id", nullable = false)
    private Long refEntryId;

    @Column(name = "ref_line_item", nullable = false)
    private Integer refLineItem;

    @Column(name = "document_date")
    private LocalDate documentDate;

    @Column(name = "due_date")
    private LocalDate dueDate;

    /**
     * 状态: OPEN / CLEARED
     */
    @Column(name = "clearing_status", length = 10, nullable = false)
    private String clearingStatus;

    @Column(name = "clearing_date")
    private LocalDate clearingDate;

    @Column(name = "clearing_doc_fiscal_year")
    private Integer clearingDocFiscalYear;

    @Column(name = "clearing_doc_id")
    private Long clearingDocId;
}
