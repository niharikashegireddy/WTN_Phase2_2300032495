package com.wipro.student;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@FeignClient(name = "course-service")
public interface CourseClient {
 @GetMapping("/api/courses/{id}") CourseDto getCourse(@PathVariable("id") Long id);
 record CourseDto(Long id, String title) {}
}
