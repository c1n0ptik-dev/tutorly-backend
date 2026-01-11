package com.example.Tutorly.controller;

import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.Tutorly.dto.request.TutorFiltersDTO;
import com.example.Tutorly.dto.response.TutorPageResponseDTO;
import com.example.Tutorly.dto.StudentBookingCardDTO;
import com.example.Tutorly.dto.TutorsPageFiltersDTO;
import com.example.Tutorly.service.interfaces.StudentBookingsService;
import com.example.Tutorly.service.interfaces.TutorSearchService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/student")
public class StudentController {
    private final TutorSearchService tutorSearchService;
    private final StudentBookingsService studentBookingsService;

    @GetMapping("/tutors/filters")
    public ResponseEntity<TutorsPageFiltersDTO> getFiltersData() {
        return ResponseEntity.ok(tutorSearchService.getFiltersData());
    }

    @GetMapping("/tutors")
    public ResponseEntity<TutorPageResponseDTO> getTutorsFindPerPage(@Valid @ModelAttribute TutorFiltersDTO filters,
            @PageableDefault(size = 8, sort = "createdAt", direction = Sort.Direction.DESC) Pageable page) {
        return ResponseEntity.ok(tutorSearchService.findTutorPage(page, filters));
    }

    @GetMapping("/bookings")
    public ResponseEntity<Page<StudentBookingCardDTO>> getStudentBookings(Principal principal, @RequestParam("selectedTab") String selectedTab,
            @PageableDefault(size = 8, sort = "date", direction = Sort.Direction.ASC) Pageable page) {
        String email = principal.getName();
        Page<StudentBookingCardDTO> bookings = studentBookingsService.getStudentBookings(page, email, selectedTab);
        return ResponseEntity.ok(bookings);
    }
}
