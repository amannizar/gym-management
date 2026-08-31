-- Gym Management System - Default Data
-- Auto-executed by Spring Boot on startup (after schema.sql)

-- Default Admin Account (username: admin, password: admin123)
INSERT INTO admins (username, password)
SELECT 'admin', '$2a$10$p2hLL.8Tm54P.NsDs2Jcwuq50n6eKr0zxgjLmtvypDHdCKCs0T.we'
WHERE NOT EXISTS (SELECT 1 FROM admins WHERE username = 'admin');
