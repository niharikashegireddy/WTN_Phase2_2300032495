package com.wtn.jpaadvanced.controller;

import com.wtn.jpaadvanced.entity.Student;
import com.wtn.jpaadvanced.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }

    @PostMapping
    public Student create(@RequestBody Student student) { return service.save(student); }

    @GetMapping
    public List<Student> all() { return service.findAll(); }

    // page is zero-based: page=0 means the first page.
    @GetMapping("/page")
    public Page<Student> page(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "5") int size) {
        return service.getStudents(page, size);
    }

    @GetMapping("/sort/name")
    public Page<Student> sortByName(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "5") int size) {
        return service.sortByName(page, size);
    }

    @GetMapping("/sort/marks")
    public Page<Student> sortByMarks(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "5") int size) {
        return service.sortByMarks(page, size);
    }

    @GetMapping("/department/{name}")
    public Page<Student> byDepartment(@PathVariable String name,
                                      @RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "5") int size) {
        return service.byDepartment(name, page, size);
    }

    @GetMapping("/search/course/{courseName}")
    public List<Student> byCourse(@PathVariable String courseName) {
        return service.byCourse(courseName);
    }

    @GetMapping("/search/marks")
    public List<Student> byMarksRange(@RequestParam int min, @RequestParam int max) {
        return service.byMarksRange(min, max);
    }
}
