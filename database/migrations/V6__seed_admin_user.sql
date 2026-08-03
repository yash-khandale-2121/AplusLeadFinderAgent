-- =============================================================================
-- V6 — Seed Admin User
-- =============================================================================
-- Default admin credentials:
--   Email:    admin@aplustutors.com
--   Password: Admin@1234!
-- BCrypt hash (cost 12) of "Admin@1234!"
-- CHANGE THIS PASSWORD IMMEDIATELY after first login.
-- =============================================================================

INSERT INTO users (email, password_hash, first_name, last_name, status)
VALUES (
    'admin@aplustutors.com',
    '$2a$12$K9Bc5vmP6nHO7SaEBp9fSuSLF.TZ0F3m8T0NcH4A1Qm1H6Pj5dMUG',
    'APlus',
    'Admin',
    'ACTIVE'
);

-- Assign ADMIN role to seed user
INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id
FROM users u, roles r
WHERE u.email = 'admin@aplustutors.com'
  AND r.name  = 'ADMIN';
