package com.example.Tutorly.service;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.Tutorly.dto.TutorsPageFiltersDTO;
import com.example.Tutorly.dto.request.TutorFiltersDTO;
import com.example.Tutorly.dto.response.TutorPageResponseDTO;
import com.example.Tutorly.service.interfaces.TutorSearchService;
import com.example.Tutorly.service.tutors.FilterDataService;
import com.example.Tutorly.service.tutors.TutorPagingService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TutorSearchServiceImpl implements TutorSearchService {

    private final FilterDataService filterDataService;
    private final TutorPagingService tutorPagingService;

    @Override
    public TutorPageResponseDTO findTutorPage(Pageable page, TutorFiltersDTO filters) {
        return tutorPagingService.findTutorPage(page, filters);
    }

    @Override
    public TutorsPageFiltersDTO getFiltersData() {
        return filterDataService.getTutorFilters();
    }
}
