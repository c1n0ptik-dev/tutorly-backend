package com.example.Tutorly.dto;

import java.util.List;

import com.example.Tutorly.domain.Language;
import com.example.Tutorly.domain.Specialization;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorBookingDTO {
    private Long id;
    private String fullName;
    private String description;
    private String photo;
    private String level;
    private double rating;
    private int numberReviews;
    private int numberStudents;
    private int numberLessons;

    private List<Language> languages;
    private List<Specialization> specializations;
}
