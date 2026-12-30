package com.wtn.monolith.course;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/courses")
public class CourseController {
 private final CourseRepository repository;
 public CourseController(CourseRepository repository){this.repository=repository;}
 @GetMapping public List<Course> all(){return repository.findAll();}
 @GetMapping("/{id}") public Course one(@PathVariable Long id){return repository.findById(id).orElseThrow();}
 @PostMapping public Course create(@RequestBody Course item){item.setId(null);return repository.save(item);}
 @PutMapping("/{id}") public Course update(@PathVariable Long id,@RequestBody Course item){item.setId(id);return repository.save(item);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repository.deleteById(id);}
}
