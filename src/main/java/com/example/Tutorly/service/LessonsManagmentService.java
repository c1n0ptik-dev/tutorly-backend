package com.example.Tutorly.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.dto.response.ResponseLessonDTO;
import com.example.Tutorly.service.interfaces.ILessonsManagmentService;
import com.example.Tutorly.service.lessons.AddLessonService;
import com.example.Tutorly.service.lessons.GetLessonsService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LessonsManagmentService implements ILessonsManagmentService {
    private final AddLessonService addLessonService;
    private final GetLessonsService getLessonsService;

    @Override
    public Lesson addLesson(ResponseLessonDTO dto, String username) {
        return addLessonService.addLesson(dto, username);
    }

    @Override
    public List<ResponseLessonDTO> getLessonsPerTutor(Long tutorId) {
        return getLessonsService.getLessonsPerTutor(tutorId);
    }
}
