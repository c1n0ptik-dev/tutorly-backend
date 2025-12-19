package com.example.Tutorly.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataLessonRepository;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataTutorRepository;
import com.example.Tutorly.repository.entity.LessonEntity;
import com.example.Tutorly.repository.entity.TutorEntity;
import com.example.Tutorly.repository.entityMapper.LessonEntityMapper;
import com.example.Tutorly.repository.interfaces.ILessonRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class LessonRepository implements ILessonRepository {
    private final SpringDataLessonRepository springDataLessonRepository;
    private final SpringDataTutorRepository springDataTutorRepository;
    private final LessonEntityMapper lessonMapper;

    @Override
    public Lesson addLesson(Lesson lesson) {
        LessonEntity entity = lessonMapper.toEntity(lesson);
        if (entity == null) {
            throw new IllegalArgumentException();
        }

        return lessonMapper.toModel(springDataLessonRepository.save(entity));
    }

    @Override
    @Transactional
    public List<Lesson> getLessonsPerTutor(Long id) {
        TutorEntity entity = springDataTutorRepository.findById(id).orElseThrow(() -> new IllegalArgumentException());
        List<Lesson> lessons = entity.getLessons().stream()
                .map(lessonMapper::toModel)
                .toList();
        return lessons;
    }
}
