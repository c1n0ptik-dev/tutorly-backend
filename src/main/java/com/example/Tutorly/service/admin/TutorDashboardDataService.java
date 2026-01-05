package com.example.Tutorly.service.admin;

import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.dto.TutorPageDTO;
import com.example.Tutorly.dto.TutorStatusCountDTO;
import com.example.Tutorly.dto.request.AdminFilterDTO;
import com.example.Tutorly.service.core.TutorService;
import com.example.Tutorly.service.mapper.TutorMapper;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TutorDashboardDataService {

    private final TutorService tutorService;
    private final TutorMapper tutorMapper;

    private static final String TOTAL_TUTORS_KEY = "totalTutors";
    private static final String PENDING_TUTORS_KEY = "pendingTutors";
    private static final String VERIFIED_TUTORS_KEY = "verifiedTutors";

    public TutorStatusCountDTO getAdminDashboardData() {
        Map<String, Integer> data = tutorService.getAdminDashboardAnalytics();
        return TutorStatusCountDTO.builder()
                .totalTutors(data.get(TOTAL_TUTORS_KEY))
                .pendingTutors(data.get(PENDING_TUTORS_KEY))
                .verifiedTutors(data.get(VERIFIED_TUTORS_KEY))
                .build();
    }

    public TutorPageDTO getTutorsPerPage(Pageable pageable, AdminFilterDTO filter) {
        Page<TutorDTO> tutors = tutorService.getTutorsPerPage(pageable, filter).map(tutorMapper::toTutorDTO);

        TutorPageDTO response = TutorPageDTO.builder()
                .tutors(tutors.getContent())
                .currentPage(pageable.getPageNumber())
                .totalElements(tutors.getTotalElements())
                .totalPages(tutors.getTotalPages())
                .hasNext(tutors.hasNext())
                .hasPrevious(tutors.hasPrevious())
                .build();

        return response;
    }

}
