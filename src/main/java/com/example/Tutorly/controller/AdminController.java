package com.example.Tutorly.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.dto.TutorPageDTO;
import com.example.Tutorly.dto.TutorStatusCountDTO;
import com.example.Tutorly.dto.request.AdminFilterDTO;
import com.example.Tutorly.dto.request.TutorStatusUpdateRequestDTO;
import com.example.Tutorly.service.interfaces.AdminTutorService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/admin")
@AllArgsConstructor
public class AdminController {
    private final AdminTutorService adminManagmentService;

    @GetMapping("/tutors")
    public ResponseEntity<TutorPageDTO> getTutors(@PageableDefault(size = 10, page = 0) Pageable pageable,
            @Valid AdminFilterDTO filter) {
        return ResponseEntity.ok(adminManagmentService.getTutorsPerPage(pageable, filter));
    }

    @GetMapping("/statistic")
    public ResponseEntity<TutorStatusCountDTO> getStatusCount() {
        return ResponseEntity.ok(adminManagmentService.getAdminDashboardData());
    }

    @PatchMapping("/update")
    public ResponseEntity<TutorDTO> updateTutorStatus(@RequestBody TutorStatusUpdateRequestDTO request) {
        return ResponseEntity.ok(adminManagmentService.updateTutorStatus(request.getTutorId(), request.getStatus()));
    }
}
