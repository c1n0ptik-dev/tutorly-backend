package com.example.Tutorly.dto;

import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorPageDTO {
    private List<TutorDTO> tutors;
    private Integer currentPage;
    private Integer totalPages;
    private Long totalElements;
    private Boolean hasPrevious;
    private Boolean hasNext;
}
