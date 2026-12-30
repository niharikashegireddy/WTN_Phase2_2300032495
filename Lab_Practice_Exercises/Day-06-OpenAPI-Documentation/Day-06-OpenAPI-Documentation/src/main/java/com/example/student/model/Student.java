package com.example.student.model;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
@Schema(description = "Student details stored by the Student Management API")
public class Student {
    @Schema(description="Unique student identifier", example="1", accessMode=Schema.AccessMode.READ_ONLY)
    private Long studentId;
    @NotBlank @Size(max=100)
    @Schema(description="Student's full name", example="Asha Kumar", requiredMode=Schema.RequiredMode.REQUIRED)
    private String studentName;
    @NotBlank @Schema(description="Academic department", example="CSE", requiredMode=Schema.RequiredMode.REQUIRED)
    private String department;
    @NotBlank @Email
    @Schema(description="Student email address", example="asha@example.com", requiredMode=Schema.RequiredMode.REQUIRED)
    private String email;
    @DecimalMin("0.0") @DecimalMax("100.0")
    @Schema(description="Marks from 0 to 100", example="88.5", requiredMode=Schema.RequiredMode.REQUIRED)
    private double marks;
    public Student() {}
    public Student(Long id,String name,String dept,String email,double marks){this.studentId=id;this.studentName=name;this.department=dept;this.email=email;this.marks=marks;}
    public Long getStudentId(){return studentId;} public void setStudentId(Long v){studentId=v;}
    public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
    public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public double getMarks(){return marks;} public void setMarks(double v){this.marks=v;}
}
