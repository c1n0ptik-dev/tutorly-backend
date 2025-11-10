package com.example.Tutorly.service.interfaces;

import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.dto.TutorPageDTO;
import com.example.Tutorly.dto.TutorStatusCountDTO;

public interface IAdminService {

    TutorStatusCountDTO getAdminDashboardData();

    TutorPageDTO getTutorsPerPage(Integer pageNumber);

    TutorDTO updateTutorStatus(Long id, String status);

}