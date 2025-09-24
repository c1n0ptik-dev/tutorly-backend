package com.example.Tutorly.entity;

import java.time.LocalDateTime;

import com.example.Tutorly.entity.Enums.Role;
import com.example.Tutorly.entity.Enums.Status;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "role", discriminatorType = DiscriminatorType.STRING)
@NoArgsConstructor
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash",nullable = false)
    private String passwordHash;

    @Column(name = "photo_url")
    private String photoUrl;

    @Column(name = "photo_url")
    private String location;

    @Column(name = "time_zone",nullable = false)
    private String timeZone;

    @Column(name = "level")
    private String level;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_status")
    private Status accountStatus;


    public User(String firstName, String lastName, String email, String passwordHash, String photoUrl, String location,
            String timeZone, String level, Role role, LocalDateTime lastLogin, Status accountStatus) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.photoUrl = photoUrl;
        this.location = location;
        this.timeZone = timeZone;
        this.level = level;
        this.role = role;
        this.lastLogin = lastLogin;
        this.accountStatus = accountStatus;
    }

}
