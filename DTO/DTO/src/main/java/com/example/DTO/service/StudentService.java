package com.example.DTO.service;

import com.example.DTO.dto.CreateStudentRequestDTO;
import com.example.DTO.dto.CreateStudentResponseDTO;
import com.example.DTO.dto.UpdateStudentRequestDTO;
import com.example.DTO.dto.UpdateStudentResponseDTO;
import com.example.DTO.entity.Student;
import com.example.DTO.exception.DuplicateResourceException;
import com.example.DTO.exception.ResourceNotFoundException;
import com.example.DTO.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDTO createStudent(CreateStudentRequestDTO studentReqDto){
        Student student = mapToEntity(studentReqDto);
        if(emailExists(student)){
            throw new DuplicateResourceException("Student with email already exist");
        }
        Student studentResp = studentRepository.save(student);
        return mapToDto(studentResp);
    }

    public CreateStudentResponseDTO getStudent(Long id){
        Student getResponse = studentRepository.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student with "+ id + " not found"));

        return mapToDto(getResponse);
    }

    public List<CreateStudentResponseDTO> getListStudent(){
        List<Student> studentList = studentRepository.findByDeletedIsFalse();

        return studentList.stream()
                .map(this::mapToDto)
                .toList();
    }

    public UpdateStudentResponseDTO updattingStudent(Long id, UpdateStudentRequestDTO updateStudentReq){
        Student studentToUpdate = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student not Found"));

        studentToUpdate.setName(updateStudentReq.getName());
        studentToUpdate.setRollNo(updateStudentReq.getRollNo());
        studentToUpdate.setSubject(updateStudentReq.getSubject());
        studentToUpdate.setAge(updateStudentReq.getAge());
        studentToUpdate.setDeleted(false);
        studentToUpdate.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(studentToUpdate);

        return mapToUpdateDto(savedStudent);

    }

    public void studentDelete(Long id){
        Student isStudent = studentRepository
                .findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Student not exists"));

        studentRepository.delete(isStudent);
    }

    public void softStudentDelete(Long id){
        Student studentToSave = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student is already SoftDeleted"));

        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);

    }

    private Student mapToEntity(CreateStudentRequestDTO studentReqDto){
        Student student = new Student();

        student.setName(studentReqDto.getName());
        student.setAge((studentReqDto.getAge()));
        student.setEmail(studentReqDto.getEmail());
        student.setRollNo(studentReqDto.getRollNo());
        student.setSubject(studentReqDto.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setDeleted(false);

        return student;
    }

    private CreateStudentResponseDTO mapToDto(Student student){
        CreateStudentResponseDTO responseDto = new CreateStudentResponseDTO();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setSubject(student.getSubject());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setMessage("Student saved successfully");
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());


        return responseDto;
    }
    private UpdateStudentResponseDTO mapToUpdateDto(Student student){
        UpdateStudentResponseDTO updateStudentRes = new UpdateStudentResponseDTO();
        updateStudentRes.setAge(student.getAge());
        updateStudentRes.setId(student.getId());
        updateStudentRes.setMessage("Student is Updated");
        updateStudentRes.setUpdatedAt(LocalDateTime.now());
        updateStudentRes.setName(student.getName());
        updateStudentRes.setSubject(student.getSubject());
        updateStudentRes.setRollNo(student.getRollNo());

        return updateStudentRes;

    }

    private boolean emailExists(Student student){
       return studentRepository.existsByEmail(student.getEmail());
    }

}
