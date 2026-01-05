package com.example.Tutorly.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AccessTokenDTO {
    private final String token;
}
