package com.wtn.course;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RestController
@RequestMapping("/api/courses")
public class CourseController {
 @GetMapping
 public List<CourseDto> all() {
  return List.of(new CourseDto(101L,"Spring Boot"),new CourseDto(102L,"Microservices"));
 }
}
record CourseDto(Long courseId,String courseName) {}
