-- Update existing users with BCrypt hashed passwords
-- Hash for "password123"
UPDATE users 
SET password = '$2a$10$2KTQfT1Kd1Mmzgp/c8mM6eSEOn.cKDJqpGlpAnVM5Xrw8KO0SsdnS'
WHERE email = 'admin@blog.com';

UPDATE users 
SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy' 
WHERE email = 'john@blog.com';

UPDATE users SET role = 'ADMIN' WHERE email = 'admin@blog.com';

-- Verify
SELECT email, role FROM users;