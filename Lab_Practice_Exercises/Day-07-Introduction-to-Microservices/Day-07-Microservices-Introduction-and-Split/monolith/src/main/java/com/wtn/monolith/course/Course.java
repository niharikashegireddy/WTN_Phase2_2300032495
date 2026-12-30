package com.wtn.monolith.course;
   import jakarta.persistence.*;
   @Entity @Table(name="courses")
   public class Course {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String courseName;
private String department;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getCourseName(){return courseName;} public void setCourseName(String v){this.courseName=v;}
public String getDepartment(){return department;} public void setDepartment(String v){this.department=v;}
   }
