package com.example.Tutorly.dto.request;

import java.util.List;

import com.example.Tutorly.dto.TutorCardDTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorFindDTO {
    private List<TutorCardDTO> tutors;
    private int totalElements;
    private int totalPages;
    private int currentPage;
    private boolean hasPrevious;
    private boolean hasNext;
}
