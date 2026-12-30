package com.wtn.jpaadvanced.controller;

import com.wtn.jpaadvanced.entity.Department;
import com.wtn.jpaadvanced.repository.DepartmentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/departments")
@CrossOrigin
public class DepartmentController {
    private final DepartmentRepository repository;
    public DepartmentController(DepartmentRepository repository) { this.repository = repository; }
    @PostMapping public Department create(@RequestBody Department department) { return repository.save(department); }
    @GetMapping public List<Department> all() { return repository.findAll(); }
}
