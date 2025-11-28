package com.example.Tutorly.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.dto.TutorPageDTO;
import com.example.Tutorly.dto.TutorStatusCountDTO;
import com.example.Tutorly.dto.request.AdminFilter;
import com.example.Tutorly.dto.request.TutorStatusUpdateRequest;
import com.example.Tutorly.service.interfaces.IAdminTutorManagmentService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;


@RestController
@RequestMapping("/admin")
@AllArgsConstructor
public class AdminController {
    private final IAdminTutorManagmentService adminManagmentService;

    @GetMapping("/tutors")
    public ResponseEntity<TutorPageDTO> getTutors(@PageableDefault(size = 10, page = 0) Pageable pageable, @Valid AdminFilter filter){
        return ResponseEntity.ok(adminManagmentService.getTutorsPerPage(pageable, filter));
    }

    @GetMapping("/statistic")
    public ResponseEntity<TutorStatusCountDTO> getStatusCount(){
        return ResponseEntity.ok(adminManagmentService.getAdminDashboardData());
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<TutorDTO> updateTutorStatus(@PathVariable Long id, @RequestBody TutorStatusUpdateRequest request){
        return ResponseEntity.ok(adminManagmentService.updateTutorStatus(request.getId(), request.getStatus()));
    }
}
