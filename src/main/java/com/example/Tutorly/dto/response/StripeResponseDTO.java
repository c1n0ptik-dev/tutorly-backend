package com.example.Tutorly.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StripeResponseDTO {
    private String sessionId;
    private String url;
}
