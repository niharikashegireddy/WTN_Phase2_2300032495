package com.wtn.marksservice.repository;
import com.wtn.marksservice.model.Mark;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MarkRepository extends JpaRepository<Mark, Long> {}
