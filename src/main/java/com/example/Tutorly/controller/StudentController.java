package com.example.Tutorly.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.dto.request.TutorSearchFilter;
import com.example.Tutorly.dto.request.TutorFindDTO;
import com.example.Tutorly.service.interfaces.ITutorPagingService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/student")
public class StudentController {
    private final ITutorPagingService tutorPagingService;


    @GetMapping("/tutors")
    public ResponseEntity<TutorFindDTO> getTutorsFindPerPage(@Valid TutorSearchFilter filters,
            @PageableDefault(size = 8, sort = "createdAt", direction = Sort.Direction.DESC) Pageable page) {
        return ResponseEntity.ok(tutorPagingService.findTutorPage(page, filters));
    }
}
