package com.example.Tutorly.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LessonResponseDTO {
    private long id;
    private String lessonType;
    private int duration;
    private String format;
    private double price;
}
