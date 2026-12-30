USE student_management;

-- 1. Retrieve all students.
SELECT * FROM students;

-- 2. Find a student by email.
SELECT * FROM students WHERE email = 'asha@example.com';

-- 3. List marks with student and course names.
SELECT s.name, c.course_name, m.score
FROM marks m
JOIN students s ON s.id = m.student_id
JOIN courses c ON c.id = m.course_id
ORDER BY s.name, c.course_name;

-- 4. Calculate each student's average score.
SELECT s.id, s.name, AVG(m.score) AS average_score
FROM students s
LEFT JOIN marks m ON m.student_id = s.id
GROUP BY s.id, s.name;

-- 5. Find students whose average score is at least 80.
SELECT s.id, s.name, AVG(m.score) AS average_score
FROM students s
JOIN marks m ON m.student_id = s.id
GROUP BY s.id, s.name
HAVING AVG(m.score) >= 80;

-- 6. Count students in each department.
SELECT department, COUNT(*) AS student_count
FROM students
GROUP BY department;

-- 7. Update one student's department.
UPDATE students
SET department = 'IT'
WHERE id = 2;

-- 8. Delete a mark record by its ID (inspect the ID before running).
-- DELETE FROM marks WHERE id = 3;
