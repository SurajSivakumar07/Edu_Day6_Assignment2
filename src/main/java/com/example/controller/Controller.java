package com.example.controller;

import com.example.dto.StudentDTO;
import com.example.dto.TeacherDTO;
import com.example.service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/teachers")
@Tag(name = "Teacher Management", description = "Endpoints to handle teacher data and student-related analytics")
public class Controller {

    @Autowired
    private TeacherService teacherService;

    @GetMapping("/list")
    @Operation(summary = "Fetch all teachers", description = "Returns the complete list of teachers available in the system")
    public ResponseEntity<List<TeacherDTO>> getAllTeachers() {
        List<TeacherDTO> teachers = teacherService.getAllTeachers();
        return ResponseEntity.ok(teachers);
    }

    @PostMapping("/create")
    @Operation(summary = "Add teacher and students", description = "Creates a new teacher entity along with the associated student records")
    public ResponseEntity<TeacherDTO> createTeacher(@RequestBody TeacherDTO teacherDTO) {
        TeacherDTO savedTeacher = teacherService.createTeacherWithStudents(teacherDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTeacher);
    }

    @GetMapping("/details/{id}")
    @Operation(summary = "Retrieve teacher details", description = "Fetches teacher information using the provided teacher ID")
    public ResponseEntity<TeacherDTO> getTeacherById(@PathVariable Integer id) {
        return teacherService.getTeacherById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/dept/{department}/students")
    @Operation(summary = "List students by department", description = "Provides all students associated with teachers from the given department")
    public ResponseEntity<List<StudentDTO>> getStudentsByDepartment(@PathVariable String department) {
        List<StudentDTO> students = teacherService.getStudentsByDepartment(department);
        if (students.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(students);
    }

    @GetMapping("/dept/{department}/avg-marks")
    @Operation(summary = "Department average score", description = "Computes the average student marks for a specified department")
    public ResponseEntity<Map<String, Object>> getAverageMarkByDepartment(@PathVariable String department) {
        Double averageMark = teacherService.getAverageMarkByDepartment(department);
        if (averageMark == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(Map.of(
                "department", department,
                "averageMark", averageMark));
    }
}
