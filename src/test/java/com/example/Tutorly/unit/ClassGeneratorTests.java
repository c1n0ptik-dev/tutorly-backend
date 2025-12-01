package com.example.Tutorly.unit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.Tutorly.domain.RecurringAvailability;
import com.example.Tutorly.domain.TimeRange;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.request.GenerateClassesDTO;
import com.example.Tutorly.service.classes.ClassesGeneratorService;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.domain.Class;

@ExtendWith(MockitoExtension.class)
public class ClassGeneratorTests {
    @Mock
    private ClassService classService;

    @InjectMocks
    private ClassesGeneratorService classesGeneratorService;

    @Test
    public void generateClasses_validRequest_default_shouldReturnList() {
        Tutor tutor = Tutor.builder().classLength(1).build();

        List<TimeRange> times = new ArrayList<>(Arrays.asList(
                TimeRange.builder().start(LocalDateTime.of(LocalDate.now(), LocalTime.of(13, 0)))
                        .end(LocalDateTime.of(LocalDate.now(), LocalTime.of(14, 0))).build()));

        List<RecurringAvailability> template = new ArrayList<>(Arrays.asList(
                RecurringAvailability.builder().day(DayOfWeek.MONDAY).times(times).tutor(tutor).build()));

        List<LocalDate> exceptions = new ArrayList<>();

        GenerateClassesDTO dto = GenerateClassesDTO.builder().template(template).exceptions(exceptions).tutor(tutor)
                .build();

        doNothing().when(classService).save(any(Class.class));

        List<Class> result = classesGeneratorService.generateClasses(dto);

        assertEquals(result.size(), 5);
    }

    @Test
    public void generateClasses_validRequest_withException_shouldReturnList() {
        Tutor tutor = Tutor.builder().classLength(1).build();

        List<TimeRange> times = new ArrayList<>(Arrays.asList(
                TimeRange.builder().start(LocalDateTime.of(LocalDate.now(), LocalTime.of(13, 0)))
                        .end(LocalDateTime.of(LocalDate.now(), LocalTime.of(14, 0))).build()));

        List<RecurringAvailability> template = new ArrayList<>(Arrays.asList(
                RecurringAvailability.builder().day(DayOfWeek.MONDAY).times(times).tutor(tutor).build()));

        List<LocalDate> exceptions = new ArrayList<>(List.of(LocalDate.of(2025, 12, 1)));

        GenerateClassesDTO dto = GenerateClassesDTO.builder().template(template).exceptions(exceptions).tutor(tutor)
                .build();

        doNothing().when(classService).save(any(Class.class));

        List<Class> result = classesGeneratorService.generateClasses(dto);

        assertEquals(result.size(), 4);
    }

    @Test
    public void generateClasses_validRequest_multipleTimesPerDay_shouldReturnList() {
        Tutor tutor = Tutor.builder().classLength(1).build();

        List<TimeRange> times = new ArrayList<>(Arrays.asList(
                TimeRange.builder().start(LocalDateTime.of(LocalDate.now(), LocalTime.of(13, 0)))
                        .end(LocalDateTime.of(LocalDate.now(), LocalTime.of(14, 0))).build(), (
                TimeRange.builder().start(LocalDateTime.of(LocalDate.now(), LocalTime.of(17, 0)))
                        .end(LocalDateTime.of(LocalDate.now(), LocalTime.of(19, 0))).build())));

        List<RecurringAvailability> template = new ArrayList<>(Arrays.asList(
                RecurringAvailability.builder().day(DayOfWeek.MONDAY).times(times).tutor(tutor).build()));

        List<LocalDate> exceptions = new ArrayList<>();

        GenerateClassesDTO dto = GenerateClassesDTO.builder().template(template).exceptions(exceptions).tutor(tutor)
                .build();

        doNothing().when(classService).save(any(Class.class));

        List<Class> result = classesGeneratorService.generateClasses(dto);

        assertEquals(result.size(), 15);
    }
}
