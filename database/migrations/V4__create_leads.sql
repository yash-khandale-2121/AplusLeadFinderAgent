-- =============================================================================
-- V4 — Leads (Extracted & Scored Lead Records)
-- =============================================================================

CREATE TYPE lead_status AS ENUM ('NEW', 'CONTACTED', 'QUALIFIED', 'CLOSED_WON', 'CLOSED_LOST');
CREATE TYPE lead_mode   AS ENUM ('HOME_TUITION', 'ONLINE', 'CENTRE', 'ANY', 'UNKNOWN');
CREATE TYPE lead_gender AS ENUM ('MALE_TUTOR', 'FEMALE_TUTOR', 'ANY', 'UNKNOWN');
CREATE TYPE lead_tier   AS ENUM ('HOT', 'WARM', 'COLD');  -- HOT>=90, WARM>=70, COLD<70

CREATE TABLE leads (
    id              BIGSERIAL PRIMARY KEY,
    raw_post_id     BIGINT NOT NULL UNIQUE REFERENCES raw_posts(id) ON DELETE RESTRICT,
    group_id        BIGINT NOT NULL REFERENCES facebook_groups(id) ON DELETE RESTRICT,

    -- AI-extracted contact info
    contact_name    VARCHAR(255),
    contact_phone   VARCHAR(50),
    contact_location VARCHAR(255),
    city            VARCHAR(100),
    area            VARCHAR(100),

    -- AI-extracted tuition details
    subject         VARCHAR(255),
    subjects        TEXT[],         -- multi-subject if mentioned
    board           VARCHAR(100),   -- CBSE, ICSE, IB, State, etc.
    class_grade     VARCHAR(50),    -- Class 8, Grade 10, etc.
    budget          VARCHAR(100),   -- raw string: "5000/month", "3-4k"
    budget_min      NUMERIC(10,2),  -- parsed minimum
    budget_max      NUMERIC(10,2),  -- parsed maximum
    mode            lead_mode NOT NULL DEFAULT 'UNKNOWN',
    gender_pref     lead_gender NOT NULL DEFAULT 'UNKNOWN',
    urgency_text    VARCHAR(255),   -- raw urgency: "immediately", "ASAP"
    urgency_score   SMALLINT CHECK (urgency_score BETWEEN 0 AND 10),

    -- AI scoring
    lead_score      SMALLINT NOT NULL CHECK (lead_score BETWEEN 0 AND 100),
    tier            lead_tier NOT NULL,
    score_breakdown JSONB,          -- {"completeness":40,"urgency":30,"budget":20,"location":10}

    -- Workflow
    status          lead_status NOT NULL DEFAULT 'NEW',
    assigned_to     BIGINT REFERENCES users(id) ON DELETE SET NULL,
    notes           TEXT,

    -- Timestamps
    lead_detected_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at       TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Indexes
CREATE INDEX idx_leads_group_id     ON leads(group_id);
CREATE INDEX idx_leads_score        ON leads(lead_score DESC);
CREATE INDEX idx_leads_tier         ON leads(tier);
CREATE INDEX idx_leads_status       ON leads(status);
CREATE INDEX idx_leads_city         ON leads(city);
CREATE INDEX idx_leads_subject      ON leads(subject);
CREATE INDEX idx_leads_detected_at  ON leads(lead_detected_at DESC);
CREATE INDEX idx_leads_assigned_to  ON leads(assigned_to);

CREATE TRIGGER trg_leads_updated_at
    BEFORE UPDATE ON leads
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
