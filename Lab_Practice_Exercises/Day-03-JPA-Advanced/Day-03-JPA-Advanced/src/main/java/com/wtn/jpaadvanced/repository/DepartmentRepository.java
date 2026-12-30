package com.wtn.jpaadvanced.repository;

import com.wtn.jpaadvanced.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}
