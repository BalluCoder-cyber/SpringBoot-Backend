package com.example.DTO.controller;

import com.example.DTO.dto.CreateStudentRequestDTO;
import com.example.DTO.dto.CreateStudentResponseDTO;
import com.example.DTO.dto.UpdateStudentRequestDTO;
import com.example.DTO.dto.UpdateStudentResponseDTO;
import com.example.DTO.entity.Student;
import com.example.DTO.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/studentsDTO")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }
    // create student method
    @PostMapping
    public ResponseEntity<CreateStudentResponseDTO> createStudent(@Valid @RequestBody CreateStudentRequestDTO studentReqDto){

        CreateStudentResponseDTO studentResponseDto = studentService.createStudent(studentReqDto);
        return ResponseEntity.ok(studentResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDTO> getStudent(@PathVariable Long id){
        CreateStudentResponseDTO studentgeted = studentService.getStudent(id);

        return ResponseEntity.ok(studentgeted);
    }

    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDTO>> allStudent(){
        List<CreateStudentResponseDTO> getAllStudent = studentService.getListStudent();

        return ResponseEntity.ok(getAllStudent);
    }

    @PutMapping
    public ResponseEntity<UpdateStudentResponseDTO> updateStudent(@Valid @RequestParam Long id, @RequestBody UpdateStudentRequestDTO studentReq){
        UpdateStudentResponseDTO updatedStudent = studentService.updattingStudent(id,studentReq);

        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteStudent(@RequestParam Long id){
        studentService.studentDelete(id);
        return  ResponseEntity.noContent().build();
    }

    @PatchMapping("softDelete")
    public ResponseEntity<String> softDelete(@RequestParam Long id){
        studentService.softStudentDelete(id);
        return  ResponseEntity.ok("Student successfully softDeleted Softly");
    }
}
