package com.example.Tutorly.dto.request;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorSearchFilter {
    private Double price;
    private String country;
    private LocalDateTime date;
    private List<String> alsoSpeaks;
    private List<String> specializations;
    private String sortBy;
    private String search;
    private Boolean verified;
}
