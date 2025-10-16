package com.example.Tutorly.entity;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@SuperBuilder
public class User implements UserDetails {

    @Id
    @Setter
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(name = "fullName", nullable = false)
    private String fullName;

    @Setter
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String password;

    @Setter
    @Column(name = "photo_url")
    private String photoUrl;

    @Setter
    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public User(Long id, String fullName, String email, String password, String photoUrl,
            LocalDateTime lastLogin) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.photoUrl = photoUrl;
        this.lastLogin = lastLogin;
    }

    public void setHashedPassword(String password) {
        this.password = password;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (this instanceof Admin admin) {
            switch (admin.getAdminLevel()) {
                case MODERATOR:
                    return List.of(new SimpleGrantedAuthority("MODERATOR"));
                case SUPERADMIN:
                    return List.of(new SimpleGrantedAuthority("SUPERADMIN"));
                case SUPPORT_STAFF:
                    return List.of(new SimpleGrantedAuthority("SUPPORT_STAFF"));
                default:
                    return List.of();
            }
        } else if (this instanceof Student) {
            return List.of(new SimpleGrantedAuthority("STUDENT"));
        }

        else if (this instanceof Tutor) {
            return List.of(new SimpleGrantedAuthority("TUTOR"));
        }
        return List.of();

    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }
}
