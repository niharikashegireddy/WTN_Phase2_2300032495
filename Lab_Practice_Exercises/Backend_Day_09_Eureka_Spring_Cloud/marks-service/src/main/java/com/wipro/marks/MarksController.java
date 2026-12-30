package com.wipro.marks;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/marks")
public class MarksController {
 @GetMapping("/{studentId}") public Marks get(@PathVariable Long studentId) {
   return new Marks(studentId, 88, 91, 85);
 }
 public record Marks(Long studentId, int java, int spring, int database) {}
}
