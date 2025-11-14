package com.example.Tutorly.service.interfaces;

import org.springframework.data.domain.Pageable;

import com.example.Tutorly.dto.request.TutorSearchFilter;
import com.example.Tutorly.dto.request.TutorFindDTO;

public interface IStudentService {

    TutorFindDTO findTutorPage(Pageable page, TutorSearchFilter filters);

}