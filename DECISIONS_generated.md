# Decisions Log — APlus Lead Hunter

> Architecture Decision Records (ADR). Every major technical decision is recorded here.

## 2026-08-03 — Monorepo Architecture
**Decision:** Monorepo with backend, frontend, ai-service, playwright-monitor, database, docker, docs.
**Reason:** Easier versioning, shared code, unified CI/CD.
**Status:** Accepted

## 2026-08-03 — Backend
**Decision:** Spring Boot 3 + Java 21.
**Reason:** Enterprise scalability, performance, security.
**Status:** Accepted

## 2026-08-03 — AI Service
**Decision:** Separate FastAPI microservice.
**Status:** Accepted

## 2026-08-03 — Database
**Decision:** PostgreSQL + Redis.
**Status:** Accepted

## 2026-08-03 — Frontend
**Decision:** Next.js + TypeScript + Tailwind + Shadcn UI.
**Status:** Accepted

## 2026-08-03 — Authentication
**Decision:** JWT + Refresh Tokens + RBAC.
**Status:** Accepted

## 2026-08-03 — Automation
**Decision:** Playwright with persistent sessions and duplicate detection.
**Status:** Accepted

## 2026-08-03 — AI Pipeline
Facebook → Playwright → AI Detection → Extraction → Lead Scoring → PostgreSQL → Notifications → Dashboard.
**Status:** Accepted

## 2026-08-03 — Security
HTTPS, BCrypt, JWT, Rate Limiting, Audit Logs, Secret Management.
**Status:** Accepted

## 2026-08-03 — Definition of Done
Production-ready, tested, documented, secure, scalable, no placeholder code.
