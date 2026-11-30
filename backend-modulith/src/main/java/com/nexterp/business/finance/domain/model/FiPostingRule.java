package com.nexterp.business.finance.domain.model;

import com.nexterp.shared.data.entity.TenantAwareEntity;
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
 * 自动记账规则 (SAP OBYC 简化自研)
 * 业务事件 → 凭证行(科目/借贷/金额来源/伙伴来源) 全配置驱动
 * 客户改科目=改配置数据,零代码
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "fi_posting_rule", uniqueConstraints = @UniqueConstraint(
        name = "uk_fi_posting_rule", columnNames = {"tenant_id", "business_event", "line_item"}))
public class FiPostingRule extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 业务事件码: SD_BILLING / MM_GR / MM_INVOICE / MM_GI
     */
    @Column(name = "business_event", length = 20, nullable = false)
    private String businessEvent;

    /**
     * 规则行号 (决定凭证行顺序)
     */
    @Column(name = "line_item", nullable = false)
    private Integer lineItem;

    /**
     * 公司代码 (规则级可配)
     */
    @Column(name = "company_code", length = 4, nullable = false)
    @Builder.Default
    private String companyCode = "1000";

    /**
     * 凭证类型 (取首行)
     */
    @Column(name = "document_type_code", length = 2)
    private String documentTypeCode;

    @Column(name = "account_code", length = 10, nullable = false)
    private String accountCode;

    @Column(name = "account_id")
    private Long accountId;

    @Column(name = "account_name", length = 100)
    private String accountName;

    /**
     * 借贷: D/C
     */
    @Column(name = "debit_credit", length = 1, nullable = false)
    private String debitCredit;

    /**
     * 金额来源: NET(净额)/TAX(税额)/GROSS(总额)/ZERO(零金额占位)
     */
    @Column(name = "amount_source", length = 10, nullable = false)
    private String amountSource;

    /**
     * 伙伴来源: NONE/EVENT_CUSTOMER/EVENT_VENDOR (非 NONE 时凭证行带 partner 并生成未清项)
     */
    @Column(name = "partner_source", length = 20, nullable = false)
    @Builder.Default
    private String partnerSource = "NONE";

    /**
     * 行文本模板 ({doc} 占位)
     */
    @Column(name = "item_text_template", length = 100)
    private String itemTextTemplate;
}
