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
 * 分类账主数据 (平行账占位,对标 SAP FINSC_LEDGER)
 * 0L 主账预置;平行账插行逻辑列后续
 *
 * @author NextERP
 */
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "fi_ledger", uniqueConstraints = @UniqueConstraint(
        name = "uk_fi_ledger_tenant_code", columnNames = {"tenant_id", "ledger_code"}))
public class FiLedger extends TenantAwareEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 分类账编码 (对标 RLDNR: 0L 主账)
     */
    @Column(name = "ledger_code", length = 2, nullable = false)
    private String ledgerCode;

    @Column(name = "ledger_name", length = 100, nullable = false)
    private String ledgerName;

    /**
     * 是否主导分类账
     */
    @Column(name = "is_leading", nullable = false)
    @Builder.Default
    private Boolean isLeading = false;

    @Column(name = "status", nullable = false)
    @Builder.Default
    private Integer status = 1;
}
