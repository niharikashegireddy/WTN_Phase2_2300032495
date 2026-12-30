package com.wtn.jpaadvanced.repository;

import com.wtn.jpaadvanced.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {}
