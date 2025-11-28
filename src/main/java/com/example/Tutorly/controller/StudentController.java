package com.example.Tutorly.controller;

import java.security.Principal;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.dto.request.TutorSearchFilter;
import com.example.Tutorly.domain.Class;
import com.example.Tutorly.dto.request.TutorFindDTO;
import com.example.Tutorly.service.interfaces.IClassesManagmentService;
import com.example.Tutorly.service.interfaces.ITutorPagingService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class StudentController {
    private final ITutorPagingService tutorPagingService;
    private final IClassesManagmentService classesManagmentService;

    @GetMapping("/tutors")
    public ResponseEntity<TutorFindDTO> getTutorsFindPerPage(@Valid TutorSearchFilter filters,
            @PageableDefault(size = 8, sort = "createdAt", direction = Sort.Direction.DESC) Pageable page) {
        return ResponseEntity.ok(tutorPagingService.findTutorPage(page, filters));
    }

    @PatchMapping("/book")
    public ResponseEntity<Class> bookTheClass(Long classId, Principal principal) {
        Class bookedClass = classesManagmentService.bookClass(classId, principal);
        return ResponseEntity.ok(bookedClass);
    }
}
