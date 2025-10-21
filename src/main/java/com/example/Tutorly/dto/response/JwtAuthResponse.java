package com.example.Tutorly.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class JwtAuthResponse {
    private String token; 
}
