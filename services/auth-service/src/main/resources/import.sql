-- services/auth-service/src/main/resources/import.sql

-- 1. Create NERA Company (Handled by DataSeeder.java)
-- INSERT INTO companies (id, name, active, createdAt) 
-- VALUES ('550e8400-e29b-41d4-a716-446655440000', 'NERA Corp', true, CURRENT_TIMESTAMP);

-- 2. Create Initial Admin (Handled by DataSeeder.java)
-- Password is 'admin123' hashed with BCrypt
-- INSERT INTO users (email, password, firstName, lastName, company_id, role, apiKey, active, createdAt)
-- VALUES (
--     'admin@nera.com', 
--     '$2a$12$vI8A7sz5iIEp36yt9D1Le./NQuvD1m7Hq0/B0Y7uX2mJtJ.f.C0Sq', 
--     'Admin', 
--     'Nera', 
--     '550e8400-e29b-41d4-a716-446655440000', 
--     'ADMIN', 
--     'nera-key-admin-master', 
--     true, 
--     CURRENT_TIMESTAMP
-- );
