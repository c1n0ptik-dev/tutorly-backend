package com.example.Tutorly.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateUserDTO {
    private String fullName;
    
}
