CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

-- Spring Data JPA creates/updates the students table from the Student entity.
-- Optional sample rows after the application has started once:
INSERT INTO students (student_name, department, email, marks)
VALUES
('Ananya Rao', 'CSE', 'ananya.rao@example.com', 88),
('Rahul Kumar', 'ECE', 'rahul.kumar@example.com', 76),
('Meera Sharma', 'CSE', 'meera.sharma@example.com', 92);
