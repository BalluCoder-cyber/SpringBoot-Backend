package com.example.DTO.service;

import com.example.DTO.dto.CreateStudentRequestDTO;
import com.example.DTO.dto.CreateStudentResponseDTO;
import com.example.DTO.dto.UpdateStudentRequestDTO;
import com.example.DTO.dto.UpdateStudentResponseDTO;
import com.example.DTO.entity.Student;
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
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        Student studentResp = studentRepository.save(student);
        return mapToDto(studentResp);
    }

    public CreateStudentResponseDTO getStudent(Long id){
        Optional<Student> getResponse = studentRepository.findByIdAndDeletedIsFalse(id);
        if(! getResponse.isPresent()){
            return null;
        }
        return mapToDto(getResponse.get());
    }

    public List<CreateStudentResponseDTO> getListStudent(){
        List<Student> studentList = studentRepository.findByDeletedIsFalse();

        return studentList.stream()
                .map(this::mapToDto)
                .toList();
    }

    public UpdateStudentResponseDTO updattingStudent(Long id, UpdateStudentRequestDTO updateStudentReq){
        Optional<Student> updatedStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(! updatedStudent.isPresent()){
            return null;
        }
        Student studentToUpdate = updatedStudent.get();

        studentToUpdate.setName(updateStudentReq.getName());
        studentToUpdate.setRollNo(updateStudentReq.getRollNo());
        studentToUpdate.setSubject(updateStudentReq.getSubject());
        studentToUpdate.setAge(updateStudentReq.getAge());
        studentToUpdate.setDeleted(false);
        studentToUpdate.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(studentToUpdate);

        return mapToUpdateDto(savedStudent);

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

    private Student mapToEntity(CreateStudentRequestDTO studentReqDto){
        Student student = new Student();

        student.setName(studentReqDto.getName());
        student.setAge((studentReqDto.getAge()));
        student.setEmail(studentReqDto.getEmail());
        student.setRollNo(studentReqDto.getRollNo());
        student.setSubject(studentReqDto.getSubject());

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
}
