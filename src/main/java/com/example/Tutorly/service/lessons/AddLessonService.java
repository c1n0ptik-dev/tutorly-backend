package com.example.Tutorly.service.lessons;

import java.time.Duration;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.response.LessonResponseDTO;
import com.example.Tutorly.service.core.LessonService;
import com.example.Tutorly.service.core.TutorService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AddLessonService {
    private final LessonService lessonService;
    private final TutorService tutorService;

    public Lesson addLesson(LessonResponseDTO lessonDTO, String username) {
        Tutor tutor = tutorService.loadByUsername(username);
        Lesson lesson = Lesson.builder().duration(Duration.ofHours(lessonDTO.getDuration()))
                .lessonType(lessonDTO.getLessonType())
                .tutorId(tutor.getId()).build();

        return lessonService.save(lesson);
    }
}
