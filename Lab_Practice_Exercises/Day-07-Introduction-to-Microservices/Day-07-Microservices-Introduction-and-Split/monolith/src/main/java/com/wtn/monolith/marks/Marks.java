package com.wtn.monolith.marks;
   import jakarta.persistence.*;
   @Entity @Table(name="marks")
   public class Marks {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private Long studentId;
private Long courseId;
private Double score;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getStudentId(){return studentId;} public void setStudentId(Long v){this.studentId=v;}
public Long getCourseId(){return courseId;} public void setCourseId(Long v){this.courseId=v;}
public Double getScore(){return score;} public void setScore(Double v){this.score=v;}
   }
