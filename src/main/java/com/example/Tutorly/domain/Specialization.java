package com.example.Tutorly.domain;

import java.time.LocalDateTime;

import com.example.Tutorly.repository.entity.TutorEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class Specialization {

    private Long id;

    private String specialization;

    @JsonIgnore
    private TutorEntity tutor;

    private LocalDateTime updatedAt;

}
