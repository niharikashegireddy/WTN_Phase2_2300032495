package com.wtn.studentservice.controller;
import com.wtn.studentservice.model.Student;
import com.wtn.studentservice.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController
@RequestMapping("/students")
@CrossOrigin
public class StudentController {
  private final StudentService service;
  public StudentController(StudentService service) { this.service = service; }
  @GetMapping public List<Student> all() { return service.findAll(); }
  @GetMapping("/{id}") public Student one(@PathVariable Long id) {
    return service.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
  }
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Student create(@RequestBody Student value) { return service.save(value); }
  @PutMapping("/{id}") public Student update(@PathVariable Long id, @RequestBody Student value) {
    if (service.findById(id).isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
    value.setId(id);
    return service.save(value);
  }
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) {
    if (service.findById(id).isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
    service.delete(id);
  }
}
