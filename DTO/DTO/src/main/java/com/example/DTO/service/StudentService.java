package com.example.DTO.service;

import com.example.DTO.entity.Student;
import com.example.DTO.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student){
        student.setDeleted(false);
        Student studentCreated = studentRepository.save(student);
        return studentCreated;
    }

    public Student getStudent(Long id){
        Optional<Student> getResponse = studentRepository.findByIdAndDeletedIsFalse(id);
        if(! getResponse.isPresent()){
            return null;
        }
        return getResponse.get();
    }

    public List<Student> getListStudent(){
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        return studentList;
    }

    public Student updattingStudent(Long id, Student student){
        Optional<Student> updatedStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(! updatedStudent.isPresent()){
            return null;
        }
        Student studentToUpdate = updatedStudent.get();
        studentToUpdate.setName(student.getName());
        studentToUpdate.setEmail(student.getEmail());
        studentToUpdate.setRollNo(student.getRollNo());
        studentToUpdate.setSubject(student.getSubject());
        studentToUpdate.setAge(student.getAge());
        studentToUpdate.setDeleted(false);

        return studentRepository.save(studentToUpdate);

    }

    public boolean studentDelete(Long id){
        boolean isStudent = studentRepository.existsById(id);
        if(! isStudent){
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }

    public boolean softStudentDelete(Long id){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()){
            return false;
        }

        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);

        return true;
    }
}
