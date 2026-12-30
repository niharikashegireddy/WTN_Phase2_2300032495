package com.wtn.student;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
@RestController
@RequestMapping("/api/students")
public class StudentController {
  private final Map<Integer, Student> students = new ConcurrentHashMap<>();
  private final StudentEventPublisher publisher;
  public StudentController(StudentEventPublisher publisher) { this.publisher = publisher; }
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Student create(@Valid @RequestBody Student student) {
    if (students.putIfAbsent(student.studentId(), student) != null)
      throw new IllegalArgumentException("Student id already exists: " + student.studentId());
    publisher.publish(student);
    return student;
  }
  @GetMapping("/{id}")
  public Student get(@PathVariable int id) {
    Student student = students.get(id);
    if (student == null) throw new IllegalArgumentException("Student not found: " + id);
    return student;
  }
}
