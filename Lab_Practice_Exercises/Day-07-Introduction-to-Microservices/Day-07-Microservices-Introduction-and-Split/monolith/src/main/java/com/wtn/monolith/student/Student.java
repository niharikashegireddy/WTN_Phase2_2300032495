package com.wtn.monolith.student;
   import jakarta.persistence.*;
   @Entity @Table(name="students")
   public class Student {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String studentName;
private String department;
private String email;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getStudentName(){return studentName;} public void setStudentName(String v){this.studentName=v;}
public String getDepartment(){return department;} public void setDepartment(String v){this.department=v;}
public String getEmail(){return email;} public void setEmail(String v){this.email=v;}
   }
