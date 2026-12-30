package com.wtn.marksservice.service;
import com.wtn.marksservice.model.Mark;
import com.wtn.marksservice.repository.MarkRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class MarkService {
  private final MarkRepository repository;
  public MarkService(MarkRepository repository) { this.repository = repository; }
  public List<Mark> findAll() { return repository.findAll(); }
  public Optional<Mark> findById(Long id) { return repository.findById(id); }
  public Mark save(Mark value) { return repository.save(value); }
  public void delete(Long id) { repository.deleteById(id); }
}
