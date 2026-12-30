package com.wtn.monolith.department;
   import jakarta.persistence.*;
   @Entity @Table(name="departments")
   public class Department {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String departmentName;
private String headOfDepartment;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getDepartmentName(){return departmentName;} public void setDepartmentName(String v){this.departmentName=v;}
public String getHeadOfDepartment(){return headOfDepartment;} public void setHeadOfDepartment(String v){this.headOfDepartment=v;}
   }
