package com.example.Tutorly.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.service.interfaces.IClassesManagmentService;

import lombok.AllArgsConstructor;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.dto.request.GenerateClassesDTO;

@RestController
@RequestMapping("/tutor")
@AllArgsConstructor
public class TutorController {
    private final IClassesManagmentService classesManagmentService;

    public ResponseEntity<List<Class>> generateSchedule(GenerateClassesDTO dto) {
        return ResponseEntity.ok(classesManagmentService.generateClasses(dto));
    }
}
