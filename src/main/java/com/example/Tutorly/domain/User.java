package com.example.Tutorly.domain;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.*;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class User implements UserDetails {

    private Long id;

    private String fullName;

    private String email;

    private String password;

    private String photoUrl;

    private LocalDateTime lastLogin;

    private LocalDateTime createdAt;

    public User(Long id, String fullName, String email, String password, String photoUrl,
            LocalDateTime lastLogin) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.photoUrl = photoUrl;
        this.lastLogin = lastLogin;
        this.createdAt = LocalDateTime.now();
    }

    public void setHashedPassword(String password) {
        this.password = password;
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
