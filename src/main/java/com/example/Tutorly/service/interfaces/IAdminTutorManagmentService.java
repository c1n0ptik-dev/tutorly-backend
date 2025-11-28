package com.example.Tutorly.service.interfaces;

import org.springframework.data.domain.Pageable;

import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.dto.TutorPageDTO;
import com.example.Tutorly.dto.TutorStatusCountDTO;
import com.example.Tutorly.dto.request.AdminFilter;

public interface IAdminTutorManagmentService {

    TutorStatusCountDTO getAdminDashboardData();

    TutorPageDTO getTutorsPerPage(Pageable pageable, AdminFilter filter);

    TutorDTO updateTutorStatus(Long id, String statusString);

}