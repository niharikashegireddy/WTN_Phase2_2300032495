package com.wtn.studentservice.model;
import jakarta.persistence.*;
@Entity
public class Student {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private String name;\n      private String department;\n      private String email;\n      
  public Student() {}
  public Long getId() { return id; }
      public void setId(Long id) { this.id = id; }
  public String getName() {{ return name; }}\n      public void setName(String name) {{ this.name = name; }}\n      public String getDepartment() {{ return department; }}\n      public void setDepartment(String department) {{ this.department = department; }}\n      public String getEmail() {{ return email; }}\n      public void setEmail(String email) {{ this.email = email; }}\n      
}
