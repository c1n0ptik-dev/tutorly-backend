package com.example.Tutorly.dto.response;

import java.util.List;

import com.example.Tutorly.dto.TutorCardDTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorPageResponseDTO {
    private List<TutorCardDTO> tutors;
    private int totalItems;
    private int totalPages;
    private int currentPage;
    private boolean hasPreviousPage;
    private boolean hasNextPage;
}
