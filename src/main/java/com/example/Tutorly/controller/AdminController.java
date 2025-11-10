package com.example.Tutorly.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.dto.TutorStatusCountDTO;
import com.example.Tutorly.service.interfaces.IAdminService;

import lombok.AllArgsConstructor;


@RestController
@RequestMapping("/admin")
@AllArgsConstructor
public class AdminController {
    private final IAdminService adminService;

    @GetMapping("/statistic")
    public ResponseEntity<TutorStatusCountDTO> getStatusCount(){
        return ResponseEntity.ok(adminService.getAdminDashboardData());
    }
}
