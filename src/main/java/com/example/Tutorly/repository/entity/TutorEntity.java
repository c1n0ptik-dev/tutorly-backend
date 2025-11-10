package com.example.Tutorly.repository.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import com.example.Tutorly.enums.TutorStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Getter
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("TUTOR")
public class TutorEntity extends UserEntity {

    @Column(name = "description")
    private String description;

    @Column(name = "level")
    private String level;

    @Column(name = "location")
    private String location;

    @Column(name = "time_zone")
    private String timeZone;

    @Column(name = "hour_rate")
    private double hourRate;

    @Column(name = "rating")
    private double rating;

    @Column(name = "number_of_classes")
    private int numberOfClasses;

    @Column(name = "certification_url")
    private String certificationUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_status", nullable = false)
    private TutorStatus accountStatus;

    public TutorEntity(Long id, String fullName, String email, String password, String photoUrl,
            LocalDateTime lastLogin, LocalDateTime created_at, String description, String level, String location, String timeZone,
            double hourRate, double rating, int numberOfClasses, String certificationUrl, TutorStatus accountStatus) {
        super(id, fullName, email, password, photoUrl, lastLogin, created_at);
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
