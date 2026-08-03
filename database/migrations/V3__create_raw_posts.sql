-- =============================================================================
-- V3 — Raw Posts (Scraped Facebook Posts)
-- =============================================================================

CREATE TYPE raw_post_status AS ENUM (
    'PENDING',      -- just scraped, waiting for AI processing
    'PROCESSING',   -- AI pipeline running
    'LEAD',         -- AI confirmed it is a lead
    'REJECTED',     -- AI rejected (spam, ad, irrelevant)
    'ERROR'         -- processing failed
);

CREATE TABLE raw_posts (
    id                  BIGSERIAL PRIMARY KEY,
    group_id            BIGINT NOT NULL REFERENCES facebook_groups(id) ON DELETE CASCADE,
    session_id          BIGINT REFERENCES monitoring_sessions(id) ON DELETE SET NULL,

    -- Facebook post data
    post_hash           VARCHAR(64) NOT NULL UNIQUE,    -- SHA-256 of post content for dedup
    facebook_post_id    VARCHAR(100),                   -- FB native post ID if extractable
    author_name         VARCHAR(255),
    author_profile_url  TEXT,
    post_text           TEXT NOT NULL,
    post_url            TEXT,
    image_urls          TEXT[],                         -- array of image URLs from post
    posted_at           TIMESTAMPTZ,                    -- when the post was made on FB

    -- Processing state
    status              raw_post_status NOT NULL DEFAULT 'PENDING',
    ai_confidence       NUMERIC(5,4),                   -- detection confidence 0.0000-1.0000
    processing_error    TEXT,
    processed_at        TIMESTAMPTZ,

    scraped_at          TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Indexes
CREATE INDEX idx_raw_posts_group_id   ON raw_posts(group_id);
CREATE INDEX idx_raw_posts_status     ON raw_posts(status);
CREATE INDEX idx_raw_posts_hash       ON raw_posts(post_hash);
CREATE INDEX idx_raw_posts_scraped_at ON raw_posts(scraped_at DESC);
