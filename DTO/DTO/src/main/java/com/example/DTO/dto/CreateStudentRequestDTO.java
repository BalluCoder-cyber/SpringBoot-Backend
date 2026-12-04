package com.example.DTO.dto;

import jakarta.validation.constraints.*;

public class CreateStudentRequestDTO {
    @NotBlank(message = "Name cannot be blank or null")
    @Size(min=2,max=50,message = "Studetn name must be within 2 to 50 character")
    private String name;

    @Min(value=18,message = "age must be greater than 17")
    private int age;

    @Email(message = "Student email must be valid")
    private  String email;

    @NotNull(message = "RollNo cannot be empty")
    private Integer rollNo;

    @NotBlank(message = "Filled subject")
    private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
