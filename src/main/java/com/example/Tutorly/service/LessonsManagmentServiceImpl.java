package com.example.Tutorly.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.dto.response.LessonResponseDTO;
import com.example.Tutorly.service.interfaces.LessonsManagementService;
import com.example.Tutorly.service.lessons.AddLessonService;
import com.example.Tutorly.service.lessons.GetLessonsService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LessonsManagmentServiceImpl implements LessonsManagementService {
    private final AddLessonService addLessonService;
    private final GetLessonsService getLessonsService;

    @Override
    public Lesson addLesson(LessonResponseDTO dto, String username) {
        return addLessonService.addLesson(dto, username);
    }

    @Override
    public List<LessonResponseDTO> getLessonsPerTutor(Long tutorId) {
        return getLessonsService.getLessonsPerTutor(tutorId);
    }
}
