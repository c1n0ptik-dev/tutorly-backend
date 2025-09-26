package com.example.Tutorly.dto.tutor;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class TutorCreationDTO {

    @NotNull
    private final String firstName;

    @NotNull
    private final String lastName;

    @Email
    @NotNull
    private final String email;

    @NotNull
    @Size(min = 8, message = "Password should be at least 8 characters.")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[#?!@$%^&*\\-]).{8,}$", message = "Weak password.")
    private final String password;

    @NotNull
    private final String level;
}
