package com.example.Tutorly.service.mapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.Student;
import com.example.Tutorly.dto.request.SignUpRequestDTO;

@Component
public class StudentMapper {
    public Student toStudent(SignUpRequestDTO student) {
        return Student.builder().fullName(student.getFullName()).email(student.getEmail())
                .password(student.getPassword()).build();
    }
}
