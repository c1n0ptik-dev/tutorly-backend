package com.example.Tutorly.dto.response;

import org.springframework.http.ResponseCookie;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class TokensDTO {
    private final String accessToken;
    private final ResponseCookie refreshToken;
}
