package com.example.Tutorly.service.interfaces;

import org.springframework.data.domain.Pageable;

import com.example.Tutorly.dto.TutorsPageFiltersDTO;
import com.example.Tutorly.dto.request.TutorFiltersDTO;
import com.example.Tutorly.dto.response.TutorPageResponseDTO;

public interface TutorSearchService {

    TutorPageResponseDTO findTutorPage(Pageable page, TutorFiltersDTO filters);

    TutorsPageFiltersDTO getFiltersData();

}