package com.example.Tutorly.dto;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorsPageFiltersDTO {
    private double minPrice;
    private double maxPrice;
    private List<String> countries;
    private List<String> specializations;
    private List<String> languages;
}
