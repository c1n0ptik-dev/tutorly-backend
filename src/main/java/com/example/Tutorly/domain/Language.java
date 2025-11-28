package com.example.Tutorly.domain;

import com.example.Tutorly.repository.entity.TutorEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class Language {
  
    private Long id;

    private String language;

    private String proficiency;

    private TutorEntity tutor;

}
