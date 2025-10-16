package com.example.Tutorly.dto.tutor;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class JwtAuthResponse {
    private String token; 
}
