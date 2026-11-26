package com.orgmind.state;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;

/**
 * 实体状态投影(组织运营状态模型的"状态层")
 *
 * <p>如 SD.SalesOrder / MM.Material / PP.ProductionOrder 的当前状态。</p>
 */
@Entity
@Table(name = "state_entity", uniqueConstraints = @UniqueConstraint(
        name = "uk_state_entity_key", columnNames = {"tenant_id", "entity_type", "entity_key"}))
public class StateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tenant_id", nullable = false)
    private Long tenantId = 0L;

    @Column(name = "entity_type", nullable = false, length = 128)
    private String entityType;

    @Column(name = "entity_key", nullable = false, length = 128)
    private String entityKey;

    @Column(name = "status", nullable = false, length = 64)
    private String status;

    @Column(name = "payload", columnDefinition = "text")
    private String payload;

    /** 投影版本:每次状态转移递增(乱序检测依据) */
    @Column(name = "version", nullable = false)
    private long version = 0L;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    protected StateEntity() {
    }

    public static StateEntity of(Long tenantId, String entityType, String entityKey, String status, String payload) {
        StateEntity entity = new StateEntity();
        entity.tenantId = tenantId == null ? 0L : tenantId;
        entity.entityType = entityType;
        entity.entityKey = entityKey;
        entity.status = status;
        entity.payload = payload;
        entity.version = 1L;
        entity.updatedAt = Instant.now();
        return entity;
    }

    public void transition(String newStatus, String newPayload) {
        this.status = newStatus;
        if (newPayload != null) {
            this.payload = newPayload;
        }
        this.version++;
        this.updatedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public String getEntityType() {
        return entityType;
    }

    public String getEntityKey() {
        return entityKey;
    }

    public String getStatus() {
        return status;
    }

    public String getPayload() {
        return payload;
    }

    public long getVersion() {
        return version;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
