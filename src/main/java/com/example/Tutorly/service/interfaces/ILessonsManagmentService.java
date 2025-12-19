package com.example.Tutorly.service.interfaces;

import java.util.List;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.dto.response.ResponseLessonDTO;

public interface ILessonsManagmentService {

    Lesson addLesson(ResponseLessonDTO lessonDTO, String username);

    List<ResponseLessonDTO> getLessonsPerTutor(Long tutorId);



}