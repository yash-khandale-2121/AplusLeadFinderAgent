# APlus Lead Hunter

AI-powered SaaS that automatically discovers tutoring leads from Facebook Groups, extracts structured information using AI, scores lead quality, and presents them through a real-time dashboard.

## What This Is

APlus Lead Hunter eliminates manual searching for tuition requirements across Facebook Groups. It continuously monitors groups, detects genuine tutoring requests, extracts relevant details with AI, prioritizes leads, and notifies the operations team instantly.

## Tech Stack

- Frontend: Next.js, TypeScript, Tailwind CSS, Shadcn UI
- Backend: Spring Boot 3 (Java 21)
- AI Service: FastAPI + OpenAI/Gemini
- Automation: Playwright
- Database: PostgreSQL + Redis
- Authentication: JWT + RBAC
- Infrastructure: Docker, Nginx, GitHub Actions

## Getting Started

### Prerequisites

- Java 21
- Node.js 22+
- Python 3.12+
- Docker & Docker Compose
- PostgreSQL

### Installation

```bash
git clone <repo-url>
cd aplus-lead-hunter
docker compose up -d
```

### Environment Variables

Copy `.env.example` to `.env` and configure:

- DATABASE_URL
- REDIS_URL
- JWT_SECRET
- OPENAI_API_KEY
- FACEBOOK_EMAIL
- FACEBOOK_PASSWORD

### Run

```bash
docker compose up --build
```

### Tests

```bash
./gradlew test
npm test
pytest
```

## Project Structure

```
backend/
frontend/
ai-service/
playwright-monitor/
database/
docker/
docs/
tests/
```

## Documentation

- ARCHITECTURE.md
- PRD.md
- DECISIONS.md
- TASKS.md
- PROGRESS.md
- CLAUDE.md

## License

Private © APlus Tutors
