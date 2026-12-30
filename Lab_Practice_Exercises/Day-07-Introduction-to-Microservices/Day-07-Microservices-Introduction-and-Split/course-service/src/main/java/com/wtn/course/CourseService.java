package com.wtn.course;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CourseService {
 private final CourseRepository repository;
 public CourseService(CourseRepository repository){this.repository=repository;}
 public List<Course> findAll(){return repository.findAll();}
 public Course findById(Long id){return repository.findById(id).orElseThrow();}
 public Course save(Course item){return repository.save(item);}
 public void delete(Long id){repository.deleteById(id);}
}
