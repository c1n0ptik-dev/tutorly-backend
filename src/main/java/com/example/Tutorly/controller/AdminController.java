package com.example.Tutorly.controller;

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
import com.example.Tutorly.dto.request.TutorStatusUpdateRequest;
import com.example.Tutorly.service.interfaces.IAdminService;

import lombok.AllArgsConstructor;


@RestController
@RequestMapping("/admin")
@AllArgsConstructor
public class AdminController {
    private final IAdminService adminService;

    @GetMapping("/tutors/{page}")
    public ResponseEntity<TutorPageDTO> getTutors(@PathVariable Integer page){
        return ResponseEntity.ok(adminService.getTutorsPerPage(page));
    }

    @GetMapping("/statistic")
    public ResponseEntity<TutorStatusCountDTO> getStatusCount(){
        return ResponseEntity.ok(adminService.getAdminDashboardData());
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<TutorDTO> updateTutorStatus(@PathVariable Long id, @RequestBody TutorStatusUpdateRequest request){
        return ResponseEntity.ok(adminService.updateTutorStatus(request.getId(), request.getStatus()));
    }
}
