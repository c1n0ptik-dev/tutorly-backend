package com.example.Tutorly.domain;

import java.time.LocalDateTime;

import com.example.Tutorly.enums.AdminLevel;

import lombok.*;

@Getter
@Setter
public class Admin extends User {

    private AdminLevel adminLevel;

    public Admin(Long id, String fullName, String email, String password, String photoUrl,
            LocalDateTime lastLogin, AdminLevel adminLevel, LocalDateTime createdAt, String phoneNumber,
            String timeZone) {
        super(id, fullName, email, password, photoUrl, lastLogin, phoneNumber, timeZone, createdAt);
        this.adminLevel = adminLevel;
    }

}
