package com.wtn.marks;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class MarksService {
 private final MarksRepository repository;
 public MarksService(MarksRepository repository){this.repository=repository;}
 public List<Marks> findAll(){return repository.findAll();}
 public Marks findById(Long id){return repository.findById(id).orElseThrow();}
 public Marks save(Marks item){return repository.save(item);}
 public void delete(Long id){repository.deleteById(id);}
}
