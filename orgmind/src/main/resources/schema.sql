-- OrgMind M0 存储结构(PostgreSQL,可重复执行)
CREATE SCHEMA IF NOT EXISTS orgmind;

CREATE TABLE IF NOT EXISTS orgmind.event_log (
    id          BIGSERIAL PRIMARY KEY,
    event_type  VARCHAR(256) NOT NULL,
    event_id    VARCHAR(128) NOT NULL,
    tenant_id   BIGINT,
    payload     TEXT         NOT NULL,
    ingested_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT uk_event_log_type_id UNIQUE (event_type, event_id)
);

CREATE INDEX IF NOT EXISTS idx_event_log_ingested ON orgmind.event_log (ingested_at DESC);

CREATE TABLE IF NOT EXISTS orgmind.state_entity (
    id          BIGSERIAL PRIMARY KEY,
    tenant_id   BIGINT       NOT NULL DEFAULT 0,
    entity_type VARCHAR(128) NOT NULL,
    entity_key  VARCHAR(128) NOT NULL,
    status      VARCHAR(64)  NOT NULL,
    payload     TEXT,
    version     BIGINT       NOT NULL DEFAULT 1,
    updated_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT uk_state_entity_key UNIQUE (tenant_id, entity_type, entity_key)
);

CREATE INDEX IF NOT EXISTS idx_state_entity_type ON orgmind.state_entity (entity_type, updated_at DESC);

CREATE TABLE IF NOT EXISTS orgmind.state_metric (
    id          BIGSERIAL PRIMARY KEY,
    tenant_id   BIGINT       NOT NULL DEFAULT 0,
    metric_key  VARCHAR(128) NOT NULL,
    dims        VARCHAR(512) NOT NULL DEFAULT '{}',
    stat_window VARCHAR(32)  NOT NULL DEFAULT 'total',
    metric_value NUMERIC(20, 4) NOT NULL DEFAULT 0,
    computed_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT uk_state_metric_key UNIQUE (tenant_id, metric_key, dims, stat_window)
);
