package com.example.Tutorly.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProfileDTO {
    private String fullName;
    private String email;
    private String phoneNumber;
    private String timeZone;
    private String photoUrl;
}
