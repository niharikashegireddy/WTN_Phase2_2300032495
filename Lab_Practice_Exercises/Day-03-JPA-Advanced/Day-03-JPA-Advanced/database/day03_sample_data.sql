USE studentdb;

-- Create department and course records through the API first, then create students.
-- Example department:
-- POST http://localhost:8080/departments
-- {"departmentName":"Computer Science"}
--
-- Example courses:
-- POST http://localhost:8080/courses
-- {"courseName":"Java"}
-- {"courseName":"Database Systems"}
--
-- Then use the returned IDs in the student JSON shown in README.md.
