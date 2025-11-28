package com.example.Tutorly.service.classes;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.RecurringAvailability;
import com.example.Tutorly.domain.TimeRange;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.request.GenerateClassesDTO;
import com.example.Tutorly.enums.ClassStatus;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.domain.Class;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ClassesGeneratorService {
    private ClassService classService;

    public List<Class> generateClasses(GenerateClassesDTO dto) {
        List<Class> response = new ArrayList<>();

        List<RecurringAvailability> template = dto.getTemplate();
        Set<LocalDate> exceptionDates = new HashSet<>(dto.getExceptions());
        Tutor tutor = dto.getTutor();

        LocalDate now = LocalDate.now();
        LocalDate end = now.plusWeeks(4);

        while (!now.isAfter(end)) {
            if (exceptionDates.contains(now)) {
                now = now.plusDays(1);
                continue;
            }

            generateTimeSlots(template, tutor, now, response);
            now = now.plusDays(1);
        }
        return response;
    }

    private List<Class> generateTimeSlots(List<RecurringAvailability> template, Tutor tutor, LocalDate now,
            List<Class> response) {
        DayOfWeek today = now.getDayOfWeek();

        RecurringAvailability availability = template.stream().filter(pick -> pick.getDay() == today)
                .findFirst()
                .orElse(null);

        if (availability == null) {
            return response;
        }

        for (TimeRange time : availability.getTimes()) {
            LocalTime startTime = time.getStart().toLocalTime();
            LocalTime endTime = time.getEnd().toLocalTime();

            LocalDateTime rangeStart = now.atTime(startTime);
            LocalDateTime rangeEnd = now.atTime(endTime);
            ;
            LocalDateTime start = rangeStart;
            while (!start.plusHours(tutor.getClassLength()).isAfter(rangeEnd)) {
                LocalDateTime finish = start.plusHours(tutor.getClassLength());

                TimeRange timeRange = TimeRange.builder().start(start).end(finish).build();

                Class generatedClass = Class.builder().tutor(tutor).date(now).time(timeRange)
                        .status(ClassStatus.AVAILIABLE)
                        .build();

                response.add(generatedClass);
                classService.save(generatedClass);
                start = start.plusHours(tutor.getClassLength());
            }
        }

        return response;
    }
}
