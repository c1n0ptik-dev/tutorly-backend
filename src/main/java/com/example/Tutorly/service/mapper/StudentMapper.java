package com.example.Tutorly.service.mapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.Student;
import com.example.Tutorly.dto.request.SignUpAuthRequest;

@Component
public class StudentMapper {
    public Student toStudent(SignUpAuthRequest student) {
        return Student.builder().fullName(student.getFullName()).email(student.getEmail())
                .password(student.getPassword()).build();
    }
}
