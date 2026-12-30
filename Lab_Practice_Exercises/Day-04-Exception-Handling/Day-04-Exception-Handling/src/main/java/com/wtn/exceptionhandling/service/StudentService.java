package com.wtn.exceptionhandling.service;

import com.wtn.exceptionhandling.entity.Student;
import com.wtn.exceptionhandling.exception.*;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final Map<Long, Student> students = new LinkedHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(100);

    public StudentService() {
        Student sample = new Student(1L, "Ananya", "ananya@example.com", 91);
        students.put(1L, sample);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public Student getStudentById(Long id) {
        Student student = students.get(id);
        if (student == null) throw new StudentNotFoundException(id);
        return student;
    }

    public Student addStudent(Student student) {
        validateMarks(student.getMarks());
        boolean duplicate = students.values().stream()
            .anyMatch(existing -> existing.getEmail().equalsIgnoreCase(student.getEmail()));
        if (duplicate) throw new DuplicateStudentException(student.getEmail());

        student.setStudentId(idGenerator.incrementAndGet());
        students.put(student.getStudentId(), student);
        return student;
    }

    public Student updateStudent(Long id, Student updated) {
        Student existing = getStudentById(id);
        validateMarks(updated.getMarks());
        boolean duplicate = students.values().stream()
            .anyMatch(s -> !s.getStudentId().equals(id)
                && s.getEmail().equalsIgnoreCase(updated.getEmail()));
        if (duplicate) throw new DuplicateStudentException(updated.getEmail());

        updated.setStudentId(id);
        students.put(id, updated);
        return updated;
    }

    public void deleteStudent(Long id) {
        if (students.remove(id) == null) throw new StudentNotFoundException(id);
    }

    private void validateMarks(Integer marks) {
        if (marks == null || marks < 0 || marks > 100) {
            throw new InvalidMarksException(marks);
        }
    }
}
