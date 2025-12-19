package com.example.Tutorly.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RequestLessonDTO {
    private String lessonType;
    private Integer duration;
    private Double price;
}
