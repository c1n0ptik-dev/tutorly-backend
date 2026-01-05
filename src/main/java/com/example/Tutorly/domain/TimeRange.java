package com.example.Tutorly.domain;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TimeRange {

    private Long id;
    private LocalDateTime start;
    private LocalDateTime end;

}
