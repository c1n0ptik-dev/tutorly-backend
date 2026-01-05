package com.example.Tutorly.dto.request;

import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorFiltersDTO {
    private Double maxPrice;
    private String country;
    private List<String> speaksLanguages;
    private String specialization;
    private String search;
    private boolean verified;
}
