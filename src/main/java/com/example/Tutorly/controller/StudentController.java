package com.example.Tutorly.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.dto.request.TutorFiltersDTO;
import com.example.Tutorly.dto.response.TutorPageResponseDTO;
import com.example.Tutorly.dto.TutorsPageFiltersDTO;
import com.example.Tutorly.service.interfaces.TutorSearchService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/student")
public class StudentController {
    private final TutorSearchService tutorPagingService;

    @GetMapping("/tutors/filters")
    public ResponseEntity<TutorsPageFiltersDTO> getFiltersData() {
        return ResponseEntity.ok(tutorPagingService.getFiltersData());
    }

    @GetMapping("/tutors")
    public ResponseEntity<TutorPageResponseDTO> getTutorsFindPerPage(@Valid @ModelAttribute TutorFiltersDTO filters,
            @PageableDefault(size = 8, sort = "createdAt", direction = Sort.Direction.DESC) Pageable page) {
        return ResponseEntity.ok(tutorPagingService.findTutorPage(page, filters));
    }
}
