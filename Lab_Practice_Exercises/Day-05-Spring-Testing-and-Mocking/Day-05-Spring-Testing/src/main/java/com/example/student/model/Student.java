package com.example.student.model;
public class Student {
    private Long studentId;
    private String studentName;
    private String department;
    private String email;
    private double marks;
    public Student() {}
    public Student(Long studentId, String studentName, String department, String email, double marks) {
        this.studentId=studentId; this.studentName=studentName; this.department=department; this.email=email; this.marks=marks;
    }
    public Long getStudentId(){return studentId;} public void setStudentId(Long v){studentId=v;}
    public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
    public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public double getMarks(){return marks;} public void setMarks(double v){marks=v;}
}
