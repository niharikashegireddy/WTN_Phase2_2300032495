package com.example.student.service;
import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository){this.repository=repository;}
    public Student createStudent(Student student){student.setStudentId(null); return repository.save(student);}
    public Student getStudent(Long id){return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found: "+id));}
    public List<Student> getAllStudents(){return repository.findAll();}
    public void deleteStudent(Long id){getStudent(id); repository.deleteById(id);}
}
