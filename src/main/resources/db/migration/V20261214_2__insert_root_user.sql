INSERT INTO users (
    name,
    email,
    password,
    active,
    email_verified,
    system_role,
    created_at
)
SELECT
    'wagnerdf',
    'root@condoconnect.com',
    '$2a$10$PCSXTNAhbZ80F3w990Nin.l6/12dedDjQbZ0ypFCbPF3oz4SlI0fW',
    TRUE,
    TRUE,
    'ROOT',
    CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1
    FROM users
    WHERE system_role = 'ROOT'
);