package com.example.Tutorly.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.TutorCardDTO;
import com.example.Tutorly.dto.request.TutorFindDTO;
import com.example.Tutorly.dto.request.TutorSearchFilter;
import com.example.Tutorly.service.core.TutorService;
import com.example.Tutorly.service.interfaces.ITutorPagingService;
import com.example.Tutorly.service.mapper.TutorMapper;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TutorPagingService implements ITutorPagingService {
    private final TutorService tutorService;
    private final TutorMapper tutorMapper;

    @Override
    public TutorFindDTO findTutorPage(Pageable page, TutorSearchFilter filters) {
        Page<Tutor> tutors = tutorService.getVerifiedTutorsPerPage(page, filters);
        List<TutorCardDTO> listTutorCards = tutorMapper.toTutorCardDTO(tutors);
        TutorFindDTO data = TutorFindDTO.builder().tutors(listTutorCards).currentPage(page.getPageNumber())
                .hasNext(tutors.hasNext())
                .hasPrevious(tutors.hasPrevious())
                .totalElements(Math.toIntExact(tutorService.countVerifiedTutors(filters)))
                .totalPages(tutors.getTotalPages()).build();

        return data;
    }
}
