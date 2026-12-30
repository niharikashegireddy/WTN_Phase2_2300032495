package com.wtn.jpaadvanced.repository;

import com.wtn.jpaadvanced.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Page<Student> findByDepartment_DepartmentNameIgnoreCase(String departmentName, Pageable pageable);

    List<Student> findByDepartment_DepartmentNameIgnoreCase(String departmentName);

    List<Student> findByMarksGreaterThanEqual(Integer marks);

    @Query("SELECT s FROM Student s WHERE s.marks BETWEEN :minimum AND :maximum ORDER BY s.marks DESC")
    List<Student> findStudentsWithinMarksRange(@Param("minimum") Integer minimum,
                                               @Param("maximum") Integer maximum);

    @Query("SELECT s FROM Student s JOIN s.courses c WHERE LOWER(c.courseName) = LOWER(:courseName)")
    List<Student> findStudentsByCourse(@Param("courseName") String courseName);
}
