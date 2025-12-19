package com.example.Tutorly.service.classes;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.mapper.ClassMapper;
import com.example.Tutorly.domain.Class;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@Service
@AllArgsConstructor
public class ClassesPerLessonService {
    private final ClassService classService;
    private final ClassMapper classMapper;

    public List<ClassDTO> getAvailiableClassesPerLesson(Long lessonId) {
        List<Class> availiableClasses = classService.getAvailiableClassesPerLesson(lessonId);
        return availiableClasses.stream().map(classMapper::toDTO).toList();
    }
}
