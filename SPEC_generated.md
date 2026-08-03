# Product Specification — APlus Lead Hunter

## 1. Problem Statement

**Problem**
Parents and students frequently post tutoring requirements in Facebook Groups, but agencies manually search these posts, causing missed opportunities, delayed responses, and inconsistent lead tracking.

**Target Users**
- Tuition agencies
- Education operations teams
- Tutor coordinators
- APlus Tutors

**Why Existing Solutions Fall Short**
- Manual monitoring
- No AI qualification
- No structured lead extraction
- No automated notifications
- No centralized dashboard

---

## 2. Goal

Build an AI-powered platform that continuously monitors Facebook Groups, detects genuine tuition requirements, extracts structured lead information, scores lead quality, stores it, and notifies operators in real time.

Success Metrics:
- 95%+ lead detection precision
- <2 minute lead processing
- 24×7 automation
- Horizontal scalability

---

## 3. MVP Scope

- AI lead detection
- AI information extraction
- Playwright Facebook monitoring
- Lead scoring
- PostgreSQL storage
- Authentication (JWT/RBAC)
- Next.js dashboard
- Notifications (Email/Telegram)

---

## 4. Out of Scope

- Tutor marketplace
- Mobile applications
- Payment gateway
- Franchise management
- Multi-language UI

---

## 5. User Stories

- As an Operations Executive, I receive hot leads instantly.
- As an Admin, I manage monitored Facebook Groups.
- As a Manager, I filter leads by location, subject and score.
- As an Administrator, I monitor analytics and team performance.

---

## 6. Core User Flow

Facebook Group
→ Playwright
→ Duplicate Check
→ AI Detection
→ AI Extraction
→ Lead Scoring
→ PostgreSQL
→ Notification
→ Dashboard

---

## 7. Edge Cases

- Duplicate posts
- Deleted posts
- Login expiration
- Network failures
- Missing fields
- AI confidence below threshold
- Facebook layout changes

---

## 8. Acceptance Criteria

- New posts detected automatically
- AI extracts structured lead data
- Lead score calculated
- Hot leads trigger notifications
- Dashboard updates in real time
- All APIs tested and documented

---

## 9. Data Sensitivity

PII:
- Name
- Phone
- Location

Security:
- JWT
- RBAC
- HTTPS
- Audit Logs
- Encrypted Secrets
- GDPR-ready architecture
