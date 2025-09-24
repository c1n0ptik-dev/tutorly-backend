package com.example.Tutorly.entity;

import java.time.LocalDateTime;

import com.example.Tutorly.entity.Enums.Role;
import com.example.Tutorly.entity.Enums.Status;

import jakarta.persistence.*;
import lombok.*;

@Entity
@DiscriminatorValue("TUTOR")
@NoArgsConstructor
@Getter
@Setter
public class Tutor extends User {

    @Column(name = "hour_rate")
    private double hourRate;

    @Column(name = "rating")
    private double rating;

    @Column(name = "number_of_classes")
    private int numberOfClasses;

    @Column(name = "certification_url")
    private String certificationUrl;

    @Column(name = "is_verified")
    private boolean isVerified;

    public Tutor(String firstName, String lastName, String email, String passwordHash, String photoUrl, String location,
            String timeZone, String level, Role role, LocalDateTime lastLogin, Status accountStatus, double hourRate,
            double rating, int numberOfClasses, String certificationUrl, boolean isVerified) {
        super(firstName, lastName, email, passwordHash, photoUrl, location, timeZone, level, role, lastLogin,
                accountStatus);
        this.hourRate = hourRate;
        this.rating = rating;
        this.numberOfClasses = numberOfClasses;
        this.certificationUrl = certificationUrl;
        this.isVerified = isVerified;
    }


}
