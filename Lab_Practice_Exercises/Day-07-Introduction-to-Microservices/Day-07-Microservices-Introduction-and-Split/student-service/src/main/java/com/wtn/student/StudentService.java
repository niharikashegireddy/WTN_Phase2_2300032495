package com.wtn.student;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentService {
 private final StudentRepository repository;
 public StudentService(StudentRepository repository){this.repository=repository;}
 public List<Student> findAll(){return repository.findAll();}
 public Student findById(Long id){return repository.findById(id).orElseThrow();}
 public Student save(Student item){return repository.save(item);}
 public void delete(Long id){repository.deleteById(id);}
}
