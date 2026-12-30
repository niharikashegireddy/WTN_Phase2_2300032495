package com.example.student.repository;
import com.example.student.model.Student;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
@Repository
public class StudentRepository {
    private final Map<Long,Student> data = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);
    public Student save(Student s) {
        if(s.getStudentId()==null) s.setStudentId(sequence.incrementAndGet());
        data.put(s.getStudentId(), s); return s;
    }
    public Optional<Student> findById(Long id){return Optional.ofNullable(data.get(id));}
    public List<Student> findAll(){return new ArrayList<>(data.values());}
    public void deleteById(Long id){data.remove(id);}
    public void clear(){data.clear(); sequence.set(0);}
}
