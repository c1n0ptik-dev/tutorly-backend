package com.example.Tutorly.service.core;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.repository.interfaces.ILessonRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LessonService {
    private final ILessonRepository lessonRepository;

    public Lesson save(Lesson lesson) {
        return lessonRepository.addLesson(lesson);
    }

    public List<Lesson> getLessonsPerTutor(Long tutorId) {
        return lessonRepository.getLessonsPerTutor(tutorId);
    }
}
