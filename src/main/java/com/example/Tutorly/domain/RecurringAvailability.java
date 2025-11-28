package com.example.Tutorly.domain;

import java.time.DayOfWeek;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RecurringAvailability {
    private Long id;
    private DayOfWeek day;
    private List<TimeRange> times;
    private Tutor tutor;
}
