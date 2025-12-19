package com.example.Tutorly.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccessTokenDTO {
    private String token;
}
