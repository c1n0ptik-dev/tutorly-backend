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

    @Column(name = "description")
    private String description;

    @Column(name = "location")
    private String location;

    @Column(name = "time_zone")
    private String timeZone;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StudentStatus status;

    public StudentEntity(Long id, String fullName, String email, String passwordHash, String photoUrl,
            LocalDateTime lastLogin, LocalDateTime created_at, String description, String location, String timeZone, StudentStatus status) {
        super(id, fullName, email, passwordHash, photoUrl, lastLogin, created_at);
        this.description = description;
        this.location = location;
        this.timeZone = timeZone;
        this.status = status;
    }
}
