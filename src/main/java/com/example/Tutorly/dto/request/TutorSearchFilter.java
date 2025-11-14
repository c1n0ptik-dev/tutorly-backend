package com.example.Tutorly.dto.request;

import java.time.LocalDateTime;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorSearchFilter {
    private Integer price;
    private String country;
    private LocalDateTime date;
    private String specialties;
    private String nativeSpeaker;
    private String sortBy;
    private String search;
    private Boolean verified;
}
