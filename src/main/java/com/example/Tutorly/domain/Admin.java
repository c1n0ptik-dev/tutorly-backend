package com.example.Tutorly.domain;

import java.time.LocalDateTime;

import com.example.Tutorly.enums.AdminLevel;

import lombok.*;

@Getter
@Setter
public class Admin extends User {

    private AdminLevel adminLevel;

    public Admin(Long id, String fullName, String email, String passwordHash, String photoUrl,
            LocalDateTime lastLogin, AdminLevel adminLevel) {
        super(id, fullName, email, passwordHash, photoUrl, lastLogin);
        this.adminLevel = adminLevel;
    }

}
