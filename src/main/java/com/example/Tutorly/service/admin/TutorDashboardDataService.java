package com.example.Tutorly.service.admin;

import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.dto.TutorPageDTO;
import com.example.Tutorly.dto.TutorStatusCountDTO;
import com.example.Tutorly.dto.request.AdminFilter;
import com.example.Tutorly.service.core.TutorService;
import com.example.Tutorly.service.mapper.TutorMapper;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TutorDashboardDataService {
    private final TutorService tutorService;
    private final TutorMapper tutorMapper;

    public TutorStatusCountDTO getAdminDashboardData() {
        Map<String, Integer> data = tutorService.getAdminDashboardAnalytics();
        return TutorStatusCountDTO.builder().totalTutors(data.get("totalTutors"))
                .pendingTutors(data.get("pendingTutors")).verifiedTutors(data.get("verifiedTutors")).build();
    }

    public TutorPageDTO getTutorsPerPage(Pageable pageable, AdminFilter filter) {
        Page<TutorDTO> tutors = tutorService.getTutorsPerPage(pageable, filter).map(tutorMapper::toTutorDTO);

        TutorPageDTO response = TutorPageDTO.builder().tutors(tutors.getContent()).currentPage(pageable.getPageNumber())
                .totalElements(tutors.getTotalElements()).totalPages(tutors.getTotalPages()).hasNext(tutors.hasNext())
                .hasPrevious(tutors.hasPrevious()).build();

        return response;
    }

}
