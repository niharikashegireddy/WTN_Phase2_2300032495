package com.wtn.courseservice.model;
import jakarta.persistence.*;
@Entity
public class Course {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private String courseName;\n      private Integer durationWeeks;\n      
  public Course() {}
  public Long getId() { return id; }
      public void setId(Long id) { this.id = id; }
  public String getCourseName() {{ return courseName; }}\n      public void setCourseName(String courseName) {{ this.courseName = courseName; }}\n      public Integer getDurationWeeks() {{ return durationWeeks; }}\n      public void setDurationWeeks(Integer durationWeeks) {{ this.durationWeeks = durationWeeks; }}\n      
}
