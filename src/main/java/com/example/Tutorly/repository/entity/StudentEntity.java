package com.example.Tutorly.repository.entity;

import java.time.LocalDateTime;

import com.example.Tutorly.enums.StudentStatus;
import jakarta.persistence.*;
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
            StudentStatus status, String phoneNumber, String password, LocalDateTime createdAt) {
        super(id, fullName, email, phoneNumber, timeZone, password, photoUrl, lastLogin, createdAt);
        this.status = status;
    }
}
