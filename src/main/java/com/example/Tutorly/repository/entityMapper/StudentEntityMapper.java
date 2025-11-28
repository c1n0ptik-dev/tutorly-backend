package com.example.Tutorly.repository.entityMapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.Student;
import com.example.Tutorly.repository.entity.StudentEntity;

@Component
public class StudentEntityMapper {
    public StudentEntity toEntity(Student student) {
        if (student == null) {
            return null;
        }

        return StudentEntity.builder()
                .id(student.getId())
                .fullName(student.getFullName())
                .email(student.getEmail())
                .password(student.getPassword())
                .photoUrl(student.getPhotoUrl())
                .lastLogin(student.getLastLogin())
                .status(student.getStatus())
                .createdAt(student.getCreatedAt() == null ? LocalDateTime.now() : student.getCreatedAt())
                .build();
    }

    public Student toDomain(StudentEntity entity) {
        if (entity == null) {
            return null;
        }

        return Student.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .photoUrl(entity.getPhotoUrl())
                .lastLogin(entity.getLastLogin())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt() == null ? LocalDateTime.now() : entity.getCreatedAt())
                .build();
    }
}
