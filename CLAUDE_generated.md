# CLAUDE.md — APlus Lead Hunter

> Master instructions for any AI coding agent.

## Startup Checklist
1. Read README.md
2. Read SPEC.md
3. Read ARCHITECTURE.md
4. Read DECISIONS.md
5. Read TASKS.md
6. Read PROGRESS.md

## Mission
Build a production-ready AI SaaS for automatically discovering tutoring leads from Facebook Groups.

## Tech Stack
- Frontend: Next.js + TypeScript + Tailwind + Shadcn
- Backend: Spring Boot 3 + Java 21
- AI: FastAPI + OpenAI/Gemini
- Automation: Playwright
- Database: PostgreSQL + Redis
- Infra: Docker + GitHub Actions

## Development Rules
- Never generate placeholder code.
- Every feature must compile.
- Write tests for business logic.
- Validate all external input.
- Keep controllers thin.
- Business logic belongs in services.
- Use DTOs, repositories, mappers and global exception handling.
- Follow SOLID and Clean Architecture.
- Never hardcode secrets.
- Update documentation after major changes.

## Coding Standards
- Conventional Commits
- camelCase variables
- PascalCase classes
- kebab-case files
- Structured logging
- Swagger/OpenAPI
- JWT + RBAC

## Testing
- Unit Tests
- Integration Tests
- API Tests
- No untested production code

## Definition of Done
- Builds successfully
- Tests pass
- Documentation updated
- Secure
- Scalable
- Production ready
