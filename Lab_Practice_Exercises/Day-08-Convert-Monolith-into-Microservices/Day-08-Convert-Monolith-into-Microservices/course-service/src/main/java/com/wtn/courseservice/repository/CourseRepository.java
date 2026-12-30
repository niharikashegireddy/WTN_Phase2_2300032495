package com.wtn.courseservice.repository;
import com.wtn.courseservice.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CourseRepository extends JpaRepository<Course, Long> {}
