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
import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.dto.request.GenerateClassesRequestDTO;
import com.example.Tutorly.enums.ClassStatus;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.core.LessonService;
import com.example.Tutorly.service.mapper.ClassMapper;
import com.example.Tutorly.domain.Class;
import com.example.Tutorly.domain.Lesson;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ClassesGeneratorService {
    
    private final ClassService classService;
    private final ClassMapper classMapper;
    private final LessonService lessonService;

    public List<ClassDTO> generateClasses(GenerateClassesRequestDTO dto) {
        List<Class> generated = new ArrayList<>();

        Tutor tutor = dto.getTutor();
        List<Lesson> lessons = lessonService.getLessonsPerTutor(tutor.getId());

        List<RecurringAvailability> template = dto.getTemplate();
        Set<LocalDate> exceptionDates = new HashSet<>(dto.getExceptions());

        LocalDate now = LocalDate.now();
        LocalDate end = now.plusWeeks(2);

        for (Lesson lesson : lessons) {

            LocalDate current = now;

            while (!current.isAfter(end)) {
                if (exceptionDates.contains(current)) {
                    current = current.plusDays(1);
                    continue;
                }

                generateTimeSlots(template, tutor, current, generated, lesson);
                current = current.plusDays(1);
            }
        }

        List<Class> saved = classService.saveListClasses(generated);

        return saved.stream().map(classMapper::toDTO).toList();

    }

    private void generateTimeSlots(List<RecurringAvailability> template, Tutor tutor, LocalDate now,
            List<Class> response, Lesson lesson) {
        DayOfWeek today = now.getDayOfWeek();

        RecurringAvailability availability = template.stream().filter(pick -> pick.getDay() == today)
                .findFirst()
                .orElse(null);

        if (availability == null)
            return;

        for (TimeRange time : availability.getTimes()) {
            LocalTime startTime = time.getStart().toLocalTime();
            LocalTime endTime = time.getEnd().toLocalTime();

            LocalDateTime rangeStart = now.atTime(startTime);
            LocalDateTime rangeEnd = now.atTime(endTime);

            LocalDateTime start = rangeStart;

            Long durationMinutes = lesson.getDuration().toMinutes();

            while (!start.plusMinutes(durationMinutes).isAfter(rangeEnd)) {
                LocalDateTime finish = start.plusMinutes(durationMinutes);

                Class generatedClass = Class.builder().tutor(tutor).date(start.toLocalDate()).startTime(start)
                        .endTime(finish)
                        .price(lesson.getPrice())
                        .lessonType(lesson.getLessonType())
                        .status(ClassStatus.AVAILIABLE)
                        .build();

                response.add(generatedClass);

                start = start.plusMinutes(durationMinutes);
            }
        }
    }
}
