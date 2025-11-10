package com.example.Tutorly.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TutorStatusUpdateRequest {
    private Long id;
    private String status;
}
