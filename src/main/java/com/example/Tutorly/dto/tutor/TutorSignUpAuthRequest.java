package com.example.Tutorly.dto.tutor;


import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class TutorSignUpAuthRequest {

    @NotNull
    private final String fullName;

    @Email
    @NotNull
    private final String email;

    @NotNull
    @Size(min = 8, message = "Password should be at least 8 characters.")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[#?!@$%^&*\\-]).{8,}$", message = "Weak password.")
    private final String password;

    @NotNull
    private final String level;

    @NotNull 
    private final MultipartFile certificate;

}
