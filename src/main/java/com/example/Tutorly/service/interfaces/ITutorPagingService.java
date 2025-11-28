package com.example.Tutorly.service.interfaces;

import org.springframework.data.domain.Pageable;

import com.example.Tutorly.dto.request.TutorFindDTO;
import com.example.Tutorly.dto.request.TutorSearchFilter;

public interface ITutorPagingService {

    TutorFindDTO findTutorPage(Pageable page, TutorSearchFilter filters);

}