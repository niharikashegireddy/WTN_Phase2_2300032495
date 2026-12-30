package com.example.student.controller;
import com.example.student.model.Student;
import com.example.student.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){this.service=service;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Student create(@RequestBody Student student){return service.createStudent(student);}
    @GetMapping public List<Student> all(){return service.getAllStudents();}
    @GetMapping("/{id}") public Student one(@PathVariable Long id){return service.getStudent(id);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){service.deleteStudent(id);}
}
