# Architecture — APlus Lead Hunter

## System Overview

```
┌──────────────────────────────────────────────────────────────────┐
│                         NGINX (Port 80/443)                      │
│          Rate Limiting · SSL Termination · Reverse Proxy         │
└──────────┬──────────────────┬──────────────────┬────────────────┘
           │                  │                  │
     ┌─────▼─────┐    ┌───────▼──────┐   ┌──────▼──────┐
     │  Next.js  │    │  Spring Boot │   │   FastAPI   │
     │ Dashboard │    │   Backend    │   │  AI Service │
     │  :3000    │    │    :8080     │   │    :8000    │
     └───────────┘    └──────┬───────┘   └──────┬──────┘
                             │                  │
                   ┌─────────▼──────────────────▼─────────┐
                   │         Infrastructure Layer          │
                   │   PostgreSQL 16   │   Redis 7         │
                   │      :5432        │    :6379          │
                   └───────────────────────────────────────┘

     ┌───────────────────────────────────────────────────┐
     │           Playwright Monitor (Node.js)            │
     │  Facebook Groups → Scrape → Dedupe → Backend API  │
     └───────────────────────────────────────────────────┘
```

## Service Responsibilities

### Next.js Frontend (:3000)
- Server-side rendered dashboard (App Router)
- JWT stored in httpOnly cookies
- TanStack Query for server state
- WebSocket client for real-time lead feed
- Shadcn UI component library

### Spring Boot Backend (:8080)
- REST API (all business logic)
- JWT authentication + refresh tokens
- RBAC (ADMIN, MANAGER, OPS roles)
- WebSocket server (STOMP over SockJS)
- Flyway database migrations
- Telegram + Email notifications
- Audit logging

### FastAPI AI Service (:8000)
- Lead detection (is this a tutoring request?)
- Lead extraction (name, phone, location, subject, board, class, budget, mode, gender, urgency)
- Lead scoring (0-100)
- OCR for image posts
- Redis caching for processed post hashes

### Playwright Monitor (Node.js)
- Persistent Facebook session (storageState.json)
- Group post scraping on configurable interval
- SHA-256 deduplication via Redis
- Posts sent to backend REST API
- Error recovery (login re-auth, network retry)

### PostgreSQL (:5432)
- Primary data store
- Flyway versioned migrations

### Redis (:6379)
- JWT token blacklist
- Dedup hash cache
- AI response cache
- Rate limiting state

## Data Flow

```
Facebook Group Post
  → Playwright scrapes post text + metadata
  → SHA-256 hash → Redis check (skip if duplicate)
  → POST /api/raw-posts (Spring Boot)
  → Spring Boot calls AI Service: POST /detect
  → If is_lead=true:
      → POST /extract → structured fields
      → POST /score → lead score 0-100
      → Save Lead to PostgreSQL
      → If score >= 90 (Hot): fire Telegram notification
      → Push via WebSocket to dashboard
```

## Security Architecture

| Layer | Mechanism |
|---|---|
| Transport | HTTPS (Nginx TLS termination) |
| Authentication | JWT (access 15min + refresh 7d) |
| Authorization | RBAC (`ADMIN`, `MANAGER`, `OPS`) |
| Password Hashing | BCrypt (cost factor 12) |
| Rate Limiting | Nginx + Spring Boot bucket4j |
| Secrets | Environment variables only |
| Audit | AuditLog table for all mutations |
| PII | Encrypted at rest (PostgreSQL column encryption) |

## API Versioning
All REST endpoints are prefixed `/api/v1/`.

## Environments
- **dev** — Docker infra only, services run locally
- **prod** — Full Docker Compose stack behind Nginx
