package com.example.Tutorly.dto.request;

import java.time.LocalDate;
import java.util.List;
import com.example.Tutorly.domain.RecurringAvailability;
import com.example.Tutorly.domain.Tutor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GenerateClassesRequestDTO {
    private List<RecurringAvailability> template;
    private List<LocalDate> exceptions;
    private Tutor tutor;
}
