package com.wtn.monolith.student;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/students")
public class StudentController {
 private final StudentRepository repository;
 public StudentController(StudentRepository repository){this.repository=repository;}
 @GetMapping public List<Student> all(){return repository.findAll();}
 @GetMapping("/{id}") public Student one(@PathVariable Long id){return repository.findById(id).orElseThrow();}
 @PostMapping public Student create(@RequestBody Student item){item.setId(null);return repository.save(item);}
 @PutMapping("/{id}") public Student update(@PathVariable Long id,@RequestBody Student item){item.setId(id);return repository.save(item);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repository.deleteById(id);}
}
