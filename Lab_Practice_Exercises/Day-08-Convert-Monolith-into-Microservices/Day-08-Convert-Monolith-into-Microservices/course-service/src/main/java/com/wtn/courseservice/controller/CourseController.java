package com.wtn.courseservice.controller;
import com.wtn.courseservice.model.Course;
import com.wtn.courseservice.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController
@RequestMapping("/courses")
@CrossOrigin
public class CourseController {
  private final CourseService service;
  public CourseController(CourseService service) { this.service = service; }
  @GetMapping public List<Course> all() { return service.findAll(); }
  @GetMapping("/{id}") public Course one(@PathVariable Long id) {
    return service.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
  }
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Course create(@RequestBody Course value) { return service.save(value); }
  @PutMapping("/{id}") public Course update(@PathVariable Long id, @RequestBody Course value) {
    if (service.findById(id).isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
    value.setId(id);
    return service.save(value);
  }
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) {
    if (service.findById(id).isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
    service.delete(id);
  }
}
