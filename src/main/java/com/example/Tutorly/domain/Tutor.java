package com.example.Tutorly.domain;

import java.time.LocalDateTime;
import java.util.List;

import lombok.*;
import lombok.experimental.SuperBuilder;

import com.example.Tutorly.enums.TutorStatus;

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
    private Integer classLength;
    private Double hourRate;
    private Double rating;
    private Integer reviewCount;
    private Integer studentCount;
    private Integer numberOfClasses;
    private String certificationUrl;
    private TutorStatus accountStatus;
    private List<Specialization> specializations;
    private List<Language> languages;
    private List<Lesson> lessons;

    public Tutor(Long id, String fullName, String email, String password, String photoUrl, LocalDateTime lastLogin,
            String description, String level, String location, String timeZone,
            Integer classLength, Double hourRate, Double rating, Integer reviewCount, Integer studentCount,
            Integer numberOfClasses, String certificationUrl, TutorStatus accountStatus, String phoneNumber,
            LocalDateTime createdAt) {
        super(id, fullName, email, password, photoUrl, lastLogin, phoneNumber, timeZone, createdAt);
        this.description = description;
        this.level = level;
        this.location = location;
        this.timeZone = timeZone;
        this.classLength = classLength;
        this.hourRate = hourRate;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.studentCount = studentCount;
        this.numberOfClasses = numberOfClasses;
        this.certificationUrl = certificationUrl;
        this.accountStatus = accountStatus;
    }

}
