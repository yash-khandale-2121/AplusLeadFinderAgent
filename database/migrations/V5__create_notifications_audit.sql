-- =============================================================================
-- V5 — Notifications & Audit Logs
-- =============================================================================

-- ─── Notifications ────────────────────────────────────────────────────────────

CREATE TYPE notification_channel AS ENUM ('TELEGRAM', 'EMAIL', 'IN_APP');
CREATE TYPE notification_status  AS ENUM ('PENDING', 'SENT', 'FAILED', 'READ');

CREATE TABLE notifications (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT REFERENCES users(id) ON DELETE CASCADE,   -- NULL = broadcast
    lead_id     BIGINT REFERENCES leads(id) ON DELETE CASCADE,
    channel     notification_channel NOT NULL,
    status      notification_status NOT NULL DEFAULT 'PENDING',
    title       VARCHAR(255) NOT NULL,
    body        TEXT NOT NULL,
    sent_at     TIMESTAMPTZ,
    read_at     TIMESTAMPTZ,
    error_msg   TEXT,
    retry_count SMALLINT NOT NULL DEFAULT 0,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- ─── Audit Logs ───────────────────────────────────────────────────────────────

CREATE TABLE audit_logs (
    id              BIGSERIAL PRIMARY KEY,
    user_id         BIGINT REFERENCES users(id) ON DELETE SET NULL,
    action          VARCHAR(100) NOT NULL,  -- e.g. USER_LOGIN, LEAD_STATUS_CHANGED
    entity_type     VARCHAR(100),           -- e.g. Lead, User, FacebookGroup
    entity_id       BIGINT,
    old_value       JSONB,
    new_value       JSONB,
    ip_address      INET,
    user_agent      TEXT,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Indexes
CREATE INDEX idx_notifications_user_id  ON notifications(user_id);
CREATE INDEX idx_notifications_lead_id  ON notifications(lead_id);
CREATE INDEX idx_notifications_status   ON notifications(status);
CREATE INDEX idx_notifications_created  ON notifications(created_at DESC);

CREATE INDEX idx_audit_logs_user_id     ON audit_logs(user_id);
CREATE INDEX idx_audit_logs_action      ON audit_logs(action);
CREATE INDEX idx_audit_logs_entity      ON audit_logs(entity_type, entity_id);
CREATE INDEX idx_audit_logs_created     ON audit_logs(created_at DESC);
