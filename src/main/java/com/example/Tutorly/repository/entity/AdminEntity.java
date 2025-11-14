package com.example.Tutorly.repository.entity;

import java.time.LocalDateTime;

import com.example.Tutorly.enums.AdminLevel;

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
public class AdminEntity extends UserEntity {

    @Column(name = "admin_level")
    private AdminLevel adminLevel;

    public AdminEntity(Long id, String fullName, String email, String passwordHash, String photoUrl,
            LocalDateTime lastLogin, LocalDateTime created_at, AdminLevel adminLevel) {
        super(id, fullName, email, passwordHash, photoUrl, lastLogin, created_at);
        this.adminLevel = adminLevel;
    }

}
