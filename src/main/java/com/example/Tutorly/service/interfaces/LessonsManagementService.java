package com.example.Tutorly.service.interfaces;

import java.util.List;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.dto.response.LessonResponseDTO;

public interface LessonsManagementService {

    Lesson addLesson(LessonResponseDTO lessonDTO, String username);

    List<LessonResponseDTO> getLessonsPerTutor(Long tutorId);

}