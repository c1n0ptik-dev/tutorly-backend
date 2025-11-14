package com.example.Tutorly.repository.entity;

import java.time.LocalDateTime;

import com.example.Tutorly.enums.StudentStatus;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
@DiscriminatorValue("STUDENT")
public class StudentEntity extends UserEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "student_status")
    private StudentStatus status;

    public StudentEntity(Long id, String fullName, String email, String passwordHash, String photoUrl,
            LocalDateTime lastLogin, LocalDateTime created_at, String description, String location, String timeZone,
            StudentStatus status) {
        super(id, fullName, email, passwordHash, photoUrl, lastLogin, created_at);
        this.status = status;
    }
}
