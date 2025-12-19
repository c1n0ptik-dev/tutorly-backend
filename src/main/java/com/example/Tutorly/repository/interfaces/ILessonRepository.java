package com.example.Tutorly.repository.interfaces;

import java.util.List;

import com.example.Tutorly.domain.Lesson;

public interface ILessonRepository {

    Lesson addLesson(Lesson lesson);

    List<Lesson> getLessonsPerTutor(Long id);

}