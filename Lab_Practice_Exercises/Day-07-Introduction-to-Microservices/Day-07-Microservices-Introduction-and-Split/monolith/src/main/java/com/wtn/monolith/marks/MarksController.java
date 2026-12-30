package com.wtn.monolith.marks;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/marks")
public class MarksController {
 private final MarksRepository repository;
 public MarksController(MarksRepository repository){this.repository=repository;}
 @GetMapping public List<Marks> all(){return repository.findAll();}
 @GetMapping("/{id}") public Marks one(@PathVariable Long id){return repository.findById(id).orElseThrow();}
 @PostMapping public Marks create(@RequestBody Marks item){item.setId(null);return repository.save(item);}
 @PutMapping("/{id}") public Marks update(@PathVariable Long id,@RequestBody Marks item){item.setId(id);return repository.save(item);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repository.deleteById(id);}
}
