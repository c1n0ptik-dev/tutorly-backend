package com.example.Tutorly.domain;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TimeRange {

    private Long id;
    @Setter
    private LocalDateTime start;
    private LocalDateTime end;

    public void setEnd(LocalDateTime end) {
        if (end.isAfter(this.start)) {
            this.end = end;
        }
    }
}
