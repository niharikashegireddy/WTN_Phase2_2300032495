package com.wtn.marksservice.controller;
import com.wtn.marksservice.model.Mark;
import com.wtn.marksservice.service.MarkService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController
@RequestMapping("/marks")
@CrossOrigin
public class MarkController {
  private final MarkService service;
  public MarkController(MarkService service) { this.service = service; }
  @GetMapping public List<Mark> all() { return service.findAll(); }
  @GetMapping("/{id}") public Mark one(@PathVariable Long id) {
    return service.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mark not found"));
  }
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Mark create(@RequestBody Mark value) { return service.save(value); }
  @PutMapping("/{id}") public Mark update(@PathVariable Long id, @RequestBody Mark value) {
    if (service.findById(id).isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Mark not found");
    value.setId(id);
    return service.save(value);
  }
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) {
    if (service.findById(id).isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Mark not found");
    service.delete(id);
  }
}
