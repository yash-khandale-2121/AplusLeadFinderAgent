# API Reference — APlus Lead Hunter

Base URL: `https://<host>/api/v1`
All endpoints require `Authorization: Bearer <access_token>` unless marked **[PUBLIC]**.

---

## Auth

| Method | Path | Access | Description |
|---|---|---|---|
| POST | `/auth/login` | PUBLIC | Login, returns access + refresh tokens |
| POST | `/auth/refresh` | PUBLIC | Exchange refresh token for new access token |
| POST | `/auth/logout` | Authenticated | Invalidate refresh token |

---

## Users

| Method | Path | Access | Description |
|---|---|---|---|
| GET | `/users` | ADMIN | List all users |
| POST | `/users` | ADMIN | Create user |
| GET | `/users/{id}` | ADMIN/SELF | Get user by ID |
| PUT | `/users/{id}` | ADMIN/SELF | Update user |
| DELETE | `/users/{id}` | ADMIN | Delete user |

---

## Facebook Groups

| Method | Path | Access | Description |
|---|---|---|---|
| GET | `/groups` | MANAGER+ | List all configured groups |
| POST | `/groups` | ADMIN | Add group to monitor |
| PUT | `/groups/{id}` | ADMIN | Update group config |
| DELETE | `/groups/{id}` | ADMIN | Remove group |
| POST | `/groups/{id}/start` | ADMIN | Enable monitoring |
| POST | `/groups/{id}/stop` | ADMIN | Disable monitoring |

---

## Leads

| Method | Path | Access | Description |
|---|---|---|---|
| GET | `/leads` | OPS+ | List leads (filter: score, status, location, subject, date) |
| GET | `/leads/{id}` | OPS+ | Get lead detail |
| PUT | `/leads/{id}/status` | OPS+ | Update lead status (NEW, CONTACTED, CLOSED) |
| GET | `/leads/stats` | MANAGER+ | Hot/Warm/Cold counts, daily trend |

---

## Notifications

| Method | Path | Access | Description |
|---|---|---|---|
| GET | `/notifications` | Authenticated | List user notifications |
| PUT | `/notifications/{id}/read` | Authenticated | Mark as read |

---

## Health

| Method | Path | Access | Description |
|---|---|---|---|
| GET | `/health` | PUBLIC | Service health status |

---

## WebSocket

Connect to `ws://<host>/ws` using SockJS.
Subscribe to `/topic/leads` for real-time new lead events.
Subscribe to `/user/queue/notifications` for per-user notifications.
