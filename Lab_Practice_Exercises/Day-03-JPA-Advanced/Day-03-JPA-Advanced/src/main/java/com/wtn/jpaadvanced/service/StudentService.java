package com.wtn.jpaadvanced.service;

import com.wtn.jpaadvanced.entity.Student;
import com.wtn.jpaadvanced.repository.StudentRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) { this.repository = repository; }

    public Student save(Student student) { return repository.save(student); }
    public List<Student> findAll() { return repository.findAll(); }

    public Page<Student> getStudents(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    public Page<Student> sortByName(int page, int size) {
        return repository.findAll(PageRequest.of(page, size, Sort.by("studentName").ascending()));
    }

    public Page<Student> sortByMarks(int page, int size) {
        return repository.findAll(PageRequest.of(page, size, Sort.by("marks").descending()));
    }

    public Page<Student> byDepartment(String department, int page, int size) {
        return repository.findByDepartment_DepartmentNameIgnoreCase(
            department, PageRequest.of(page, size, Sort.by("studentName").ascending()));
    }

    public List<Student> byCourse(String course) { return repository.findStudentsByCourse(course); }
    public List<Student> byMarksRange(int min, int max) {
        return repository.findStudentsWithinMarksRange(min, max);
    }
}
