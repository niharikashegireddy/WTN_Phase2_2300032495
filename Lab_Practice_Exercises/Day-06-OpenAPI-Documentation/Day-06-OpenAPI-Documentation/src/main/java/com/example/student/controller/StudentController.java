package com.example.student.controller;
import com.example.student.model.Student;
import com.example.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
@Tag(name="Students", description="Create, retrieve, update and delete student records")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){this.service=service;}

    @Operation(summary="Create a student", description="Creates a student record and returns the generated student ID.")
    @ApiResponses({@ApiResponse(responseCode="201",description="Student created"),@ApiResponse(responseCode="400",description="Invalid request body")})
    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody Student student){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(student));}

    @Operation(summary="Get all students", description="Returns all student records currently stored.")
    @ApiResponse(responseCode="200",description="Student list returned")
    @GetMapping
    public List<Student> all(){return service.findAll();}

    @Operation(summary="Get student by ID", description="Finds one student using the unique student ID.")
    @ApiResponses({@ApiResponse(responseCode="200",description="Student found"),@ApiResponse(responseCode="404",description="Student ID does not exist")})
    @GetMapping("/{id}")
    public ResponseEntity<Student> one(@Parameter(description="Unique student ID",example="1") @PathVariable Long id){
        return service.find(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @Operation(summary="Update a student", description="Replaces the editable details for an existing student.")
    @ApiResponses({@ApiResponse(responseCode="200",description="Student updated"),@ApiResponse(responseCode="400",description="Invalid request body"),@ApiResponse(responseCode="404",description="Student ID does not exist")})
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@Parameter(description="Unique student ID",example="1") @PathVariable Long id,@Valid @RequestBody Student student){
        return service.update(id,student).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @Operation(summary="Delete a student", description="Deletes the student record matching the supplied ID.")
    @ApiResponses({@ApiResponse(responseCode="204",description="Student deleted"),@ApiResponse(responseCode="404",description="Student ID does not exist")})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@Parameter(description="Unique student ID",example="1") @PathVariable Long id){
        return service.delete(id)?ResponseEntity.noContent().build():ResponseEntity.notFound().build();
    }
}
