-- =============================================================================
-- V2 — Facebook Groups (Monitored Groups Configuration)
-- =============================================================================

CREATE TYPE group_status AS ENUM ('ACTIVE', 'PAUSED', 'ERROR');

CREATE TABLE facebook_groups (
    id                      BIGSERIAL PRIMARY KEY,
    name                    VARCHAR(255) NOT NULL,
    facebook_group_id       VARCHAR(100) NOT NULL UNIQUE,   -- FB numeric group ID
    group_url               TEXT NOT NULL,
    status                  group_status NOT NULL DEFAULT 'ACTIVE',
    poll_interval_seconds   INT NOT NULL DEFAULT 120,       -- how often to scrape
    max_posts_per_poll      INT NOT NULL DEFAULT 50,        -- posts fetched per cycle
    last_polled_at          TIMESTAMPTZ,
    last_error              TEXT,                           -- last error message if any
    error_count             INT NOT NULL DEFAULT 0,
    added_by_user_id        BIGINT REFERENCES users(id) ON DELETE SET NULL,
    created_at              TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at              TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Monitoring sessions — one record per scraping run
CREATE TABLE monitoring_sessions (
    id                  BIGSERIAL PRIMARY KEY,
    group_id            BIGINT NOT NULL REFERENCES facebook_groups(id) ON DELETE CASCADE,
    started_at          TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    ended_at            TIMESTAMPTZ,
    posts_scraped       INT NOT NULL DEFAULT 0,
    posts_new           INT NOT NULL DEFAULT 0,
    leads_found         INT NOT NULL DEFAULT 0,
    status              VARCHAR(50) NOT NULL DEFAULT 'RUNNING',  -- RUNNING, COMPLETED, FAILED
    error_message       TEXT
);

-- Indexes
CREATE INDEX idx_facebook_groups_status    ON facebook_groups(status);
CREATE INDEX idx_facebook_groups_fb_id     ON facebook_groups(facebook_group_id);
CREATE INDEX idx_monitoring_sessions_group ON monitoring_sessions(group_id);
CREATE INDEX idx_monitoring_sessions_start ON monitoring_sessions(started_at DESC);

CREATE TRIGGER trg_facebook_groups_updated_at
    BEFORE UPDATE ON facebook_groups
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
