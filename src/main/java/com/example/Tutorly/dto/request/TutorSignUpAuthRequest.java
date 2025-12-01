package com.example.Tutorly.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TutorSignUpAuthRequest {

    @NotNull
    private String fullName;

    @Email
    @NotNull
    private String email;

    @NotNull
    @Size(min = 8, message = "Password should be at least 8 characters.")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[#?!@$%^&*\\-]).{8,}$", message = "Weak password.")
    private String password;

    @NotNull
    private String level;
}
