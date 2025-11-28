package com.example.Tutorly.domain;

import java.time.LocalDateTime;

import com.example.Tutorly.repository.entity.TutorEntity;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class Specialization {

    private Long id;

    private String specialization;

    private TutorEntity tutor;

    private LocalDateTime updatedAt;

}
