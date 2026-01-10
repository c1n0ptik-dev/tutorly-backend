package com.example.Tutorly.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.service.interfaces.ClassesManagementService;
import com.example.Tutorly.service.interfaces.LessonsManagementService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import com.example.Tutorly.domain.Lesson;
import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.dto.request.GenerateClassesRequestDTO;
import com.example.Tutorly.dto.response.LessonResponseDTO;

@RestController
@RequestMapping("/tutor")
@AllArgsConstructor
public class TutorController {
    private final ClassesManagementService classesManagmentService;
    private final LessonsManagementService lessonsManagmentService;
    

    @PostMapping("/schedule")
    public ResponseEntity<List<ClassDTO>> generateSchedule(GenerateClassesRequestDTO dto) {
        return ResponseEntity.ok(classesManagmentService.generateClasses(dto));
    }

    @PostMapping("/lessons")
    public ResponseEntity<Lesson> addLesson(@Valid LessonResponseDTO lessonDTO, Principal principal) {
        return ResponseEntity.ok(lessonsManagmentService.addLesson(lessonDTO, principal.getName()));
    }
}
