package com.example.Tutorly.service;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.dto.TutorPageDTO;
import com.example.Tutorly.dto.TutorStatusCountDTO;
import com.example.Tutorly.dto.request.AdminFilter;
import com.example.Tutorly.service.admin.ChangeStatusService;
import com.example.Tutorly.service.admin.TutorDashboardDataService;
import com.example.Tutorly.service.interfaces.IAdminTutorManagmentService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdminTutorManagmentService implements IAdminTutorManagmentService {
    private final ChangeStatusService changeStatusService;
    private final TutorDashboardDataService tutorDashboardDataService;

    @Override
    public TutorStatusCountDTO getAdminDashboardData() {
        return tutorDashboardDataService.getAdminDashboardData();
    }

    @Override
    public TutorPageDTO getTutorsPerPage(Pageable pageable, AdminFilter filter) {
        return tutorDashboardDataService.getTutorsPerPage(pageable, filter);
    }

    @Override
    public TutorDTO updateTutorStatus(Long id, String statusString) {
        return changeStatusService.updateTutorStatus(id, statusString);
    }

}
