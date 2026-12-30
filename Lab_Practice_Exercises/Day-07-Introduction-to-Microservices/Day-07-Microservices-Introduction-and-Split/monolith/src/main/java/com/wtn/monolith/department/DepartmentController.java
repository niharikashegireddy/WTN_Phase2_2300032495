package com.wtn.monolith.department;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/departments")
public class DepartmentController {
 private final DepartmentRepository repository;
 public DepartmentController(DepartmentRepository repository){this.repository=repository;}
 @GetMapping public List<Department> all(){return repository.findAll();}
 @GetMapping("/{id}") public Department one(@PathVariable Long id){return repository.findById(id).orElseThrow();}
 @PostMapping public Department create(@RequestBody Department item){item.setId(null);return repository.save(item);}
 @PutMapping("/{id}") public Department update(@PathVariable Long id,@RequestBody Department item){item.setId(id);return repository.save(item);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repository.deleteById(id);}
}
