package com.example.Tutorly.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorDTO {
    private Long id;
    private String email;
    private String fullName;
    private String photoUrl;
    private String description;
    private String level;
    private String location;
    private String timeZone;
    private Double hourRate;
    private Double rating;
    private String certificationUrl;
    private Integer numberOfClasses;
    private String accountStatus;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime createdAt;
}
