package com.wtn.jpaadvanced.controller;

import com.wtn.jpaadvanced.entity.Course;
import com.wtn.jpaadvanced.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
@CrossOrigin
public class CourseController {
    private final CourseRepository repository;
    public CourseController(CourseRepository repository) { this.repository = repository; }
    @PostMapping public Course create(@RequestBody Course course) { return repository.save(course); }
    @GetMapping public List<Course> all() { return repository.findAll(); }
}
