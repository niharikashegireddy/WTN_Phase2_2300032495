package com.wtn.student;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    private final CourseClient courseClient;

    public CourseService(CourseClient courseClient) {
        this.courseClient = courseClient;
    }

    @CircuitBreaker(name = "courseService", fallbackMethod = "coursesFallback")
    public List<CourseDto> getCourses() {
        return courseClient.getCourses();
    }

    // Fallback signature must match the original arguments plus the exception.
    public List<CourseDto> coursesFallback(Throwable exception) {
        return List.of(new CourseDto(-1L,
                "Course service temporarily unavailable - fallback response"));
    }
}
