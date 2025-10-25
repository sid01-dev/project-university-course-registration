-- Sample data
INSERT INTO courses (code, title, credits, capacity) VALUES
('CS101', 'Introduction to Computer Science', 4, 30),
('MATH201', 'Calculus II', 3, 25),
('PHYS150', 'General Physics', 4, 20),
('ENG101', 'English Composition', 3, 40),
('HIST210', 'World History', 3, 35),
('BIO110', 'Introduction to Biology', 4, 25);

-- Demo student: username=student, password=password (BCrypt hash)
-- Generate a BCrypt hash (example using Java or external tool) and replace below.
INSERT INTO students (username, password_hash) VALUES
('student', '$2a$10$replace_with_bcrypt_hash_of_password');
