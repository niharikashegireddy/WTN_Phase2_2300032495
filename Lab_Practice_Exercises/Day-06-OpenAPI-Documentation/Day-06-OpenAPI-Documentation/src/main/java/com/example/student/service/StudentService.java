package com.example.student.service;
import com.example.student.model.Student;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
@Service
public class StudentService {
    private final Map<Long,Student> students=new ConcurrentHashMap<>();
    private final AtomicLong ids=new AtomicLong();
    public Student create(Student s){s.setStudentId(ids.incrementAndGet());students.put(s.getStudentId(),s);return s;}
    public List<Student> findAll(){return new ArrayList<>(students.values());}
    public Optional<Student> find(Long id){return Optional.ofNullable(students.get(id));}
    public Optional<Student> update(Long id,Student s){
        if(!students.containsKey(id))return Optional.empty();
        s.setStudentId(id);students.put(id,s);return Optional.of(s);
    }
    public boolean delete(Long id){return students.remove(id)!=null;}
}
