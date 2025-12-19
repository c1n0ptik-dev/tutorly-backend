package com.example.Tutorly.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StripeResponse {
    private String sessionId;
    private String url;
}
