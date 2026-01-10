package com.example.Tutorly.domain;

import java.time.LocalDateTime;

import com.example.Tutorly.enums.StudentStatus;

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

    public Student(Long id, String fullName, String email, String password, String photoUrl,
            LocalDateTime lastLogin, String description, String location, String timeZone, StudentStatus status,
            LocalDateTime createdAt, String phoneNumber) {
        super(id, fullName, email, password, photoUrl, lastLogin, phoneNumber, timeZone, createdAt);
        this.description = description;
        this.location = location;
        this.timeZone = timeZone;
        this.status = status;
    }
}
