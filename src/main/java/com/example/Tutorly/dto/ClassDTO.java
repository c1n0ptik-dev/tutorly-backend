package com.example.Tutorly.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.Tutorly.enums.ClassStatus;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClassDTO {
    private Long id;
    private Long tutorId;
    private Long studentId;
    private String lessonType;

    private Double price;
    private ClassStatus status;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate date;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime startTime;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime endTime;

    private String notes;
    private String meetingLink;
}
