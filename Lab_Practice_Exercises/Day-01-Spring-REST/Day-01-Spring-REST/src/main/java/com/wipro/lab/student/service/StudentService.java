package com.wipro.lab.student.service;

import com.wipro.lab.student.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class StudentService {
    private final Map<Long, Student> students = new LinkedHashMap<>();
    private long nextId = 1;

    public StudentService() {
        save(new Student(null, "Ananya Rao", "CSE", "ananya@example.com", 88.5));
        save(new Student(null, "Rahul Kumar", "ECE", "rahul@example.com", 79.0));
    }

    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    public Student findById(Long id) {
        return students.get(id);
    }

    public Student save(Student student) {
        if (student.getStudentId() == null) {
            student.setStudentId(nextId++);
        } else {
            nextId = Math.max(nextId, student.getStudentId() + 1);
        }
        students.put(student.getStudentId(), student);
        return student;
    }

    public Student update(Long id, Student updatedStudent) {
        if (!students.containsKey(id)) {
            return null;
        }
        updatedStudent.setStudentId(id);
        students.put(id, updatedStudent);
        return updatedStudent;
    }

    public boolean delete(Long id) {
        return students.remove(id) != null;
    }
}
