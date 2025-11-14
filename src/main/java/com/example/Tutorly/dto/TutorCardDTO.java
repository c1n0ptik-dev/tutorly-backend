package com.example.Tutorly.dto;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorCardDTO {
    private Long id;
    private String fullName;
    private String photo;
    private String level;
    private int length;
    private String description;
    private double price;
    private double rating;
    private int numberReviews;
    private int numberStudents;
    private int numberLessons;
    private List<String> specializations;
}
