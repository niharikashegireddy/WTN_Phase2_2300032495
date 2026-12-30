package com.wtn.student;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/students")
public class StudentController {
 private final StudentService service;
 public StudentController(StudentService service){this.service=service;}
 @GetMapping public List<Student> all(){return service.findAll();}
 @GetMapping("/{id}") public Student one(@PathVariable Long id){return service.findById(id);}
 @PostMapping public Student create(@RequestBody Student item){item.setId(null);return service.save(item);}
 @PutMapping("/{id}") public Student update(@PathVariable Long id,@RequestBody Student item){item.setId(id);return service.save(item);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}
