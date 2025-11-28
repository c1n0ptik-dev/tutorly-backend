package com.example.Tutorly.domain;

import java.time.LocalDateTime;

import com.example.Tutorly.enums.StudentStatus;

import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Student extends User {

    private String description;

    private String location;

    private String timeZone;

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
