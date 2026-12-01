package com.example.DTO.controller;

import com.example.DTO.dto.CreateStudentRequestDTO;
import com.example.DTO.dto.CreateStudentResponseDTO;
import com.example.DTO.dto.UpdateStudentRequestDTO;
import com.example.DTO.dto.UpdateStudentResponseDTO;
import com.example.DTO.entity.Student;
import com.example.DTO.service.StudentService;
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
    @PostMapping("create")
    public ResponseEntity<CreateStudentResponseDTO> createStudent(@RequestBody CreateStudentRequestDTO studentReqDto){

        CreateStudentResponseDTO studentResponseDto = studentService.createStudent(studentReqDto);
        return ResponseEntity.ok(studentResponseDto);
    }

    @GetMapping("get")
    public ResponseEntity<CreateStudentResponseDTO> getStudent(@RequestParam Long id){
        CreateStudentResponseDTO studentgeted = studentService.getStudent(id);
        if(studentgeted == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentgeted);
    }

    @GetMapping("getAll")
    public ResponseEntity<List<CreateStudentResponseDTO>> allStudent(){
        List<CreateStudentResponseDTO> getAllStudent = studentService.getListStudent();
        if(getAllStudent.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(getAllStudent);
    }

    @PutMapping("update")
    public ResponseEntity<UpdateStudentResponseDTO> updateStudent(@RequestParam Long id,@RequestBody UpdateStudentRequestDTO studentReq){
        UpdateStudentResponseDTO updatedStudent = studentService.updattingStudent(id,studentReq);
        if(updatedStudent == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("deleted")
    public ResponseEntity<String> deleteStudent(@RequestParam Long id){
        boolean isDeleted = studentService.studentDelete(id);
        if(! isDeleted){
            return ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok("Student deleted");
    }

    @PatchMapping("softDelete")
    public ResponseEntity<String> softDelete(@RequestParam Long id){

        boolean isDeleted = studentService.softStudentDelete(id);
        if(! isDeleted){
            return ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok("Student deleted Softly");
    }
}
