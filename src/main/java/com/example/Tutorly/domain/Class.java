package com.example.Tutorly.domain;

import java.time.LocalDate;

import com.example.Tutorly.enums.ClassStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Class {
    private Long id;
    private Tutor tutor;
    private Student student;
    private LocalDate date;
    private TimeRange time;
    private ClassStatus status;
    private String notes;
    private String meetingLink;
}
