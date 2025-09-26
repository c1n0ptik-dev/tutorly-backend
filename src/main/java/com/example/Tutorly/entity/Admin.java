package com.example.Tutorly.entity;

import java.time.LocalDateTime;

import com.example.Tutorly.entity.Enums.AdminLevel;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    @Column(name = "admin_evel")
    private AdminLevel adminLevel;

    public Admin(Long id, String firstName, String lastName, String email, String passwordHash, String photoUrl,
            LocalDateTime lastLogin, AdminLevel adminLevel) {
        super(id, firstName, lastName, email, passwordHash, photoUrl, lastLogin);
        this.adminLevel = adminLevel;
    }

}
