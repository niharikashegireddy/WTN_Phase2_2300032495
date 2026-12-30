package com.wipro.course;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/courses")
public class CourseController {
 @GetMapping("/{id}") public Course get(@PathVariable Long id) {
   return new Course(id, id == 1 ? "Spring Boot Microservices" : "Java Backend");
 }
 public record Course(Long id, String title) {}
}
