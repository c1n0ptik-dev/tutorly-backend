package com.example.Tutorly.dto.tutor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class TutorSignInAuthRequest {
    private final String email;
    private final String password;
}
