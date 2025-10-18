package com.example.Tutorly.entity;

import java.time.LocalDateTime;

import com.example.Tutorly.entity.Enums.AdminLevel;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    @Column(name = "admin_evel")
    private AdminLevel adminLevel;

    public Admin(Long id, String fullName, String email, String passwordHash, String photoUrl,
            LocalDateTime lastLogin, AdminLevel adminLevel) {
        super(id, fullName, email, passwordHash, photoUrl, lastLogin);
        this.adminLevel = adminLevel;
    }

}
