package com.example.Tutorly.entity;

import java.time.LocalDateTime;

import com.example.Tutorly.entity.Enums.StudentStatus;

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
public class Student extends User {

    @Column(name = "description")
    private String description;

    @Column(name = "location")
    private String location;

    @Column(name = "time_zone")
    private String timeZone;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StudentStatus status;

    public Student(Long id, String fullName, String email, String passwordHash, String photoUrl,
            LocalDateTime lastLogin, String description, String location, String timeZone, StudentStatus status) {
        super(id, fullName, email, passwordHash, photoUrl, lastLogin);
        this.description = description;
        this.location = location;
        this.timeZone = timeZone;
        this.status = status;
    }
}
