package com.example.Tutorly.service.mapper;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.dto.response.ResponseLessonDTO;

@Service
public class LessonMapper {
    public ResponseLessonDTO toDTO(Lesson model) {
        if (model == null) {
            return null;
        }

        return ResponseLessonDTO.builder().id(model.getId()).duration(Math.toIntExact(model.getDuration().toMinutes()))
                .price(model.getPrice()).format(model.getFormat())
                .lessonType(model.getLessonType().toString()).build();
    }
}
