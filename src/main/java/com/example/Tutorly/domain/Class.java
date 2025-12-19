package com.example.Tutorly.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.Tutorly.enums.ClassStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Class {
    private Long id;
    private Student student;
    private Tutor tutor;

    private Double price;
    private ClassStatus status;

    private Long lessonId;
    private String lessonType;

    private LocalDate date;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    
    private String notes;
    private String meetingLink;
}
