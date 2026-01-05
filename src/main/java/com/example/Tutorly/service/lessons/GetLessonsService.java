package com.example.Tutorly.service.lessons;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.dto.response.LessonResponseDTO;
import com.example.Tutorly.service.core.LessonService;
import com.example.Tutorly.service.mapper.LessonMapper;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class GetLessonsService {
    private final LessonService lessonService;
    private final LessonMapper lessonMapper;

    public List<LessonResponseDTO> getLessonsPerTutor(Long tutorId) {
        List<Lesson> lessons = lessonService.getLessonsPerTutor(tutorId);

        return lessons.stream().map(lessonMapper::toDTO).toList();
    }
}
