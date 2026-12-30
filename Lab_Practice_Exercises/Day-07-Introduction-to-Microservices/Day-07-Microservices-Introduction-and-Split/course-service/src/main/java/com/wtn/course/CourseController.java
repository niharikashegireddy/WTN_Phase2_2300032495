package com.wtn.course;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/courses")
public class CourseController {
 private final CourseService service;
 public CourseController(CourseService service){this.service=service;}
 @GetMapping public List<Course> all(){return service.findAll();}
 @GetMapping("/{id}") public Course one(@PathVariable Long id){return service.findById(id);}
 @PostMapping public Course create(@RequestBody Course item){item.setId(null);return service.save(item);}
 @PutMapping("/{id}") public Course update(@PathVariable Long id,@RequestBody Course item){item.setId(id);return service.save(item);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}
