package com.example.Tutorly.model;

import java.time.LocalDateTime;

import lombok.*;
import lombok.experimental.SuperBuilder;

import com.example.Tutorly.enums.TeacherStatus;


@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Tutor extends User {
    private String description;

    private String level;

    private String location;

    private String timeZone;

    private double hourRate;

    private double rating;

    private int numberOfClasses;

    private String certificationUrl;

    private TeacherStatus accountStatus;

    public Tutor(Long id, String fullName, String email, String password, String photoUrl,
            LocalDateTime lastLogin, String description, String level, String location, String timeZone,
            double hourRate, double rating, int numberOfClasses, String certificationUrl, TeacherStatus accountStatus) {
        super(id, fullName, email, password, photoUrl, lastLogin);
        this.description = description;
        this.level = level;
        this.location = location;
        this.timeZone = timeZone;
        this.hourRate = hourRate;
        this.rating = rating;
        this.numberOfClasses = numberOfClasses;
        this.certificationUrl = certificationUrl;
        this.accountStatus = accountStatus;
    }
}
