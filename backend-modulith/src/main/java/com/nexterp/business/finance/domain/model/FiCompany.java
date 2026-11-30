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
 * 公司代码主数据
 * 对标 SAP T001 (BUKRS/WAERS/KTOPL/PERIV)
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "fi_company", uniqueConstraints = @UniqueConstraint(
        name = "uk_fi_company_tenant_code",
        columnNames = {"tenant_id", "company_code"}))
public class FiCompany extends TimeValidEntity {

    /**
     * 公司代码ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "company_code", length = 4, nullable = false)
    private String companyCode;

    @Column(name = "company_name", length = 100, nullable = false)
    private String companyName;

    @Column(name = "company_name_en", length = 100)
    private String companyNameEn;

    /**
     * 公司代码货币 (对标 T001.WAERS)
     */
    @Column(name = "currency_code", length = 3, nullable = false)
    private String currencyCode;

    /**
     * 关联科目表 (对标 T001.KTOPL)
     */
    @Column(name = "chart_of_accounts_id")
    private Long chartOfAccountsId;

    /**
     * 财年变式 (对标 T001.PERIV)
     */
    @Column(name = "fiscal_year_variant", length = 10)
    private String fiscalYearVariant;

    /**
     * 所属控制范围 (对标 TKA02 公司分配,简化为单向引用)
     */
    @Column(name = "controlling_area_id")
    private Long controllingAreaId;
}
