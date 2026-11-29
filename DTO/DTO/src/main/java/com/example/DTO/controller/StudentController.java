package com.example.DTO.controller;

import com.example.DTO.entity.Student;
import com.example.DTO.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Struct;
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
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        student.setDeleted(false);
        Student studentResponse = studentService.createStudent(student);
        return ResponseEntity.ok(studentResponse);
    }

    @GetMapping("get")
    public ResponseEntity<Student> getStudent(@RequestParam Long id){
        Student studentgeted = studentService.getStudent(id);
        if(studentgeted == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentgeted);
    }

    @GetMapping("getAll")
    public ResponseEntity<List<Student>> allStudent(){
        List<Student> getAllStudent = studentService.getListStudent();
        if(getAllStudent.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(getAllStudent);
    }

    @PutMapping("update")
    public ResponseEntity<Student> updateStudent(@RequestParam Long id,@RequestBody Student student){
        Student updatedStudent = studentService.updattingStudent(id,student);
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
