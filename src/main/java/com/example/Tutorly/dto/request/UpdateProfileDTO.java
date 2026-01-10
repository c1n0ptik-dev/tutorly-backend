package com.example.Tutorly.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateProfileDTO {
    private String fullName;
    private String phoneNumber;
    private String timeZone;
    private String photoUrl;
}
