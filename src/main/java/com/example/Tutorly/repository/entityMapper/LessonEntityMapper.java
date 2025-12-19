package com.example.Tutorly.repository.entityMapper;

import java.time.Duration;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.repository.entity.LessonEntity;
import com.example.Tutorly.service.core.TutorService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LessonEntityMapper {
    private final TutorService tutorService;
    private final TutorEntityMapper tutorEntityMapper;

    public Lesson toModel(LessonEntity entity) {
        if (entity == null) {
            return null;
        }

        return Lesson.builder().id(entity.getId()).lessonType(entity.getLessonType())
                .duration(Duration.ofMinutes(entity.getDuration())).format(entity.getFormat())
                .price(entity.getPrice()).tutorId(entity.getId()).build();
    }

    public LessonEntity toEntity(Lesson domain) {
        if (domain == null) {
            return null;
        }

        Tutor tutor = tutorService.findById(domain.getTutorId());

        return LessonEntity.builder().id(domain.getId()).lessonType(domain.getLessonType())
                .duration(Math.toIntExact(domain.getDuration().toMinutes())).format(domain.getFormat())
                .price(domain.getPrice()).tutor(tutorEntityMapper.tutorToTutorEntity(tutor)).build();
    }
}
