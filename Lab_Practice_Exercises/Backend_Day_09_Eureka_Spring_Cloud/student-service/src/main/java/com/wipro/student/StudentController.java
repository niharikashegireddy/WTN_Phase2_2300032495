package com.wipro.student;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
public class StudentController {
 private final CourseClient courseClient;
 public StudentController(CourseClient courseClient) { this.courseClient = courseClient; }
 @GetMapping public List<Student> all() { return List.of(new Student(1L,"Asha"), new Student(2L,"Ravi")); }
 @GetMapping("/{id}") public Student one(@PathVariable Long id) { return new Student(id, id == 1 ? "Asha" : "Ravi"); }
 @GetMapping("/{id}/course") public String course(@PathVariable Long id) {
   return "Student " + id + " -> " + courseClient.getCourse(1L);
 }
 public record Student(Long id, String name) {}
}
