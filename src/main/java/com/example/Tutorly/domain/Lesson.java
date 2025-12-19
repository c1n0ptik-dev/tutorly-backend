package com.example.Tutorly.domain;

import java.time.Duration;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Lesson {
    private Long id;
    private String lessonType;
    private Duration duration;
    private String format;
    private Double price;
    private Long tutorId;
}
