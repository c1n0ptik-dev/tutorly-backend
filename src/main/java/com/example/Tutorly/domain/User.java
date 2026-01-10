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
@Getter
@Setter
@SuperBuilder
public class User implements UserDetails {

    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String timeZone;
    private String password;
    private String photoUrl;
    private LocalDateTime lastLogin;
    private LocalDateTime createdAt;
    private List<GrantedAuthority> authorities;

    public User(Long id, String fullName, String email, String password, String photoUrl,
            LocalDateTime lastLogin, String phoneNumber, String timeZone, LocalDateTime createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.photoUrl = photoUrl;
        this.lastLogin = lastLogin;
        this.timeZone = timeZone;
        this.phoneNumber = phoneNumber;
        this.createdAt = createdAt;
    }

    public void setHashedPassword(String password) {
        this.password = password;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (this.authorities != null && !this.authorities.isEmpty()) {
            return this.authorities;
        }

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

    public void setAuthorities(List<GrantedAuthority> authorities){
        this.authorities = authorities;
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
