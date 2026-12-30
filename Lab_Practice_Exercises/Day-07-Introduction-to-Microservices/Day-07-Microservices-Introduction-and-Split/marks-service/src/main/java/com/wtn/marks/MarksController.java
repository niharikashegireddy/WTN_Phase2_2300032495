package com.wtn.marks;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/marks")
public class MarksController {
 private final MarksService service;
 public MarksController(MarksService service){this.service=service;}
 @GetMapping public List<Marks> all(){return service.findAll();}
 @GetMapping("/{id}") public Marks one(@PathVariable Long id){return service.findById(id);}
 @PostMapping public Marks create(@RequestBody Marks item){item.setId(null);return service.save(item);}
 @PutMapping("/{id}") public Marks update(@PathVariable Long id,@RequestBody Marks item){item.setId(id);return service.save(item);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}
