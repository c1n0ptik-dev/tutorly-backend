package com.example.Tutorly.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TutorStatusUpdateRequestDTO {
    private long tutorId;
    private String status;
}
