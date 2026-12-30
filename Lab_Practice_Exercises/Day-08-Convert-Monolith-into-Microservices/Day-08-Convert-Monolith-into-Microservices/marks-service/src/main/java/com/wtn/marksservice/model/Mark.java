package com.wtn.marksservice.model;
import jakarta.persistence.*;
@Entity
public class Mark {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private Long studentId;\n      private Long courseId;\n      private Integer score;\n      
  public Mark() {}
  public Long getId() { return id; }
      public void setId(Long id) { this.id = id; }
  public Long getStudentId() {{ return studentId; }}\n      public void setStudentId(Long studentId) {{ this.studentId = studentId; }}\n      public Long getCourseId() {{ return courseId; }}\n      public void setCourseId(Long courseId) {{ this.courseId = courseId; }}\n      public Integer getScore() {{ return score; }}\n      public void setScore(Integer score) {{ this.score = score; }}\n      
}
