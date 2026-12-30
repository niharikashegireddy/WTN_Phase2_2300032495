CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

CREATE TABLE IF NOT EXISTS students (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    department VARCHAR(80) NOT NULL
);

CREATE TABLE IF NOT EXISTS courses (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(120) NOT NULL,
    course_code VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS marks (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    score DECIMAL(5,2) NOT NULL,
    CONSTRAINT fk_marks_student FOREIGN KEY (student_id) REFERENCES students(id),
    CONSTRAINT fk_marks_course FOREIGN KEY (course_id) REFERENCES courses(id),
    CONSTRAINT chk_score CHECK (score >= 0 AND score <= 100)
);

INSERT INTO students(name, email, department) VALUES
('Asha', 'asha@example.com', 'CSE'),
('Ravi', 'ravi@example.com', 'ECE');

INSERT INTO courses(course_name, course_code) VALUES
('Spring Boot', 'SB101'),
('Database Systems', 'DB102');

INSERT INTO marks(student_id, course_id, score) VALUES
(1, 1, 88.00),
(1, 2, 92.00),
(2, 1, 76.00);
