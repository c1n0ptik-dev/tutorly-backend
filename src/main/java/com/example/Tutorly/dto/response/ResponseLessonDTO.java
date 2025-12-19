package com.example.Tutorly.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseLessonDTO {
    private Long id;
    private String lessonType;
    private Integer duration;
    private String format;
    private Double price;
}
