package com.orgmind.ingest;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * 原始事件账本(append-only):审计、回放、状态重建的依据。
 */
@Entity
@Table(name = "event_log", uniqueConstraints = @UniqueConstraint(
        name = "uk_event_log_type_id", columnNames = {"event_type", "event_id"}))
public class EventLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_type", nullable = false, length = 256)
    private String eventType;

    @Column(name = "event_id", nullable = false, length = 128)
    private String eventId;

    @Column(name = "tenant_id")
    private Long tenantId;

    @Column(name = "payload", nullable = false, columnDefinition = "text")
    private String payload;

    @Column(name = "ingested_at", nullable = false)
    private Instant ingestedAt = Instant.now();

    protected EventLog() {
    }

    public static EventLog of(EventEnvelope envelope) {
        EventLog log = new EventLog();
        log.eventType = envelope.eventType();
        log.eventId = envelope.eventId();
        log.tenantId = envelope.tenantId();
        log.payload = envelope.payloadJson();
        return log;
    }

    public Long getId() {
        return id;
    }

    public String getEventType() {
        return eventType;
    }

    public String getEventId() {
        return eventId;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public String getPayload() {
        return payload;
    }

    public Instant getIngestedAt() {
        return ingestedAt;
    }
}
