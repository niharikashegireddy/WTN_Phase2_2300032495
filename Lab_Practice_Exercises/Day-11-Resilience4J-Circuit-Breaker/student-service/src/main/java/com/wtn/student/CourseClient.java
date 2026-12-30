package com.wtn.student;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@FeignClient(name = "COURSE-SERVICE", path = "/api/courses")
public interface CourseClient {
    @GetMapping
    List<CourseDto> getCourses();
}
