package com.wtn.student;
import jakarta.validation.constraints.*;
public record Student(@NotNull Integer studentId, @NotBlank String studentName,
 @NotBlank String department, @Email @NotBlank String email,
 @Min(0) @Max(100) int marks) {}
