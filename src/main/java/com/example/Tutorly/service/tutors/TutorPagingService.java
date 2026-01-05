package com.example.Tutorly.service.tutors;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.TutorCardDTO;
import com.example.Tutorly.dto.request.TutorFiltersDTO;
import com.example.Tutorly.dto.response.TutorPageResponseDTO;
import com.example.Tutorly.service.core.TutorService;
import com.example.Tutorly.service.mapper.TutorMapper;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TutorPagingService {

    private final TutorService tutorService;
    private final TutorMapper tutorMapper;

    public TutorPageResponseDTO findTutorPage(Pageable page, TutorFiltersDTO filters) {
        Page<Tutor> tutors = tutorService.getVerifiedTutorsPerPage(page, filters);
        List<TutorCardDTO> listTutorCards = tutorMapper.toTutorCardDTO(tutors);
        TutorPageResponseDTO data = TutorPageResponseDTO.builder().tutors(listTutorCards)
                .currentPage(page.getPageNumber())
                .hasNextPage(tutors.hasNext())
                .hasPreviousPage(tutors.hasPrevious())
                .totalItems(Math.toIntExact(tutorService.countVerifiedTutors(filters)))
                .totalPages(tutors.getTotalPages()).build();

        return data;
    }
}
