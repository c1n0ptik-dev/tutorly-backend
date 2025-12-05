package com.example.Tutorly.dto.response;

import org.springframework.http.ResponseCookie;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class TokensDTO {
    private String accessToken;
    private ResponseCookie refreshToken;
}
