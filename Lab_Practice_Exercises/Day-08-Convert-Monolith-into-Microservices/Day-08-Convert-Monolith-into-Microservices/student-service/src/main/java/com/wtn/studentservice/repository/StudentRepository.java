package com.wtn.studentservice.repository;
import com.wtn.studentservice.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StudentRepository extends JpaRepository<Student, Long> {}
