package com.example.Tutorly.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class TutorStatusCountDTO {
    private Integer totalTutors;
    private Integer pendingTutors;
    private Integer verifiedTutors;
}
