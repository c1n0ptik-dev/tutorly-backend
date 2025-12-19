// package com.example.Tutorly.unit;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.mockito.ArgumentMatchers.any;
// import static org.mockito.Mockito.doNothing;

// import java.time.DayOfWeek;
// import java.time.LocalDate;
// import java.time.LocalDateTime;
// import java.time.LocalTime;
// import java.time.temporal.TemporalAdjusters;
// import java.util.ArrayList;
// import java.util.Arrays;
// import java.util.List;

// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.extension.ExtendWith;
// import org.mockito.InjectMocks;
// import org.mockito.Mock;
// import org.mockito.junit.jupiter.MockitoExtension;
// import org.springframework.test.context.ActiveProfiles;

// import com.example.Tutorly.domain.RecurringAvailability;
// import com.example.Tutorly.domain.TimeRange;
// import com.example.Tutorly.domain.Tutor;
// import com.example.Tutorly.dto.request.GenerateClassesDTO;
// import com.example.Tutorly.service.classes.ClassesGeneratorService;
// import com.example.Tutorly.service.core.ClassService;
// import com.example.Tutorly.domain.Class;

// @ActiveProfiles("test")
// @ExtendWith(MockitoExtension.class)
// public class ClassGeneratorTests {
//     @Mock
//     private ClassService classService;

//     @InjectMocks
//     private ClassesGeneratorService classesGeneratorService;

//     @Test
//     public void generateClasses_validRequest_default_shouldReturnList() {
//         Tutor tutor = Tutor.builder().classLength(1).build();

//         List<TimeRange> times = new ArrayList<>(Arrays.asList(
//                 TimeRange.builder().start(LocalDateTime.of(LocalDate.now(), LocalTime.of(13, 0)))
//                         .end(LocalDateTime.of(LocalDate.now(), LocalTime.of(14, 0))).build()));

//         List<RecurringAvailability> template = new ArrayList<>(Arrays.asList(
//                 RecurringAvailability.builder().day(DayOfWeek.MONDAY).times(times).tutor(tutor).build()));

//         List<LocalDate> exceptions = new ArrayList<>();

//         GenerateClassesDTO dto = GenerateClassesDTO.builder().template(template).exceptions(exceptions).tutor(tutor)
//                 .build();

//         doNothing().when(classService).save(any(Class.class));

//         List<Class> result = classesGeneratorService.generateClasses(dto);

//         LocalDate now = LocalDate.now();
//         LocalDate plusFourWeeks = now.plusWeeks(4);
//         Integer counter = 0;

//         for (LocalDate day = now; !day.isAfter(plusFourWeeks); day = day.plusDays(1)){
//                 if (day.getDayOfWeek() == DayOfWeek.MONDAY){
//                         counter ++;
//                 }
//         }

//         assertEquals(counter * 1, result.size());
//     }

//     @Test
//     public void generateClasses_validRequest_withException_shouldReturnList() {
//         Tutor tutor = Tutor.builder().classLength(1).build();

//         List<TimeRange> times = new ArrayList<>(Arrays.asList(
//                 TimeRange.builder().start(LocalDateTime.of(LocalDate.now(), LocalTime.of(13, 0)))
//                         .end(LocalDateTime.of(LocalDate.now(), LocalTime.of(14, 0))).build()));

//         List<RecurringAvailability> template = new ArrayList<>(Arrays.asList(
//                 RecurringAvailability.builder().day(DayOfWeek.MONDAY).times(times).tutor(tutor).build()));

//         LocalDate nextMonday = LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.MONDAY));
//         List<LocalDate> exceptions = new ArrayList<>(List.of(nextMonday));

//         GenerateClassesDTO dto = GenerateClassesDTO.builder().template(template).exceptions(exceptions).tutor(tutor)
//                 .build();

//         doNothing().when(classService).save(any(Class.class));

//         List<Class> result = classesGeneratorService.generateClasses(dto);

//         assertEquals(3, result.size());
//     }

//     @Test
//     public void generateClasses_validRequest_multipleTimesPerDay_shouldReturnList() {
//         Tutor tutor = Tutor.builder().classLength(1).build();

//         List<TimeRange> times = new ArrayList<>(Arrays.asList(
//                 TimeRange.builder().start(LocalDateTime.of(LocalDate.now(), LocalTime.of(13, 0)))
//                         .end(LocalDateTime.of(LocalDate.now(), LocalTime.of(14, 0))).build(), (
//                 TimeRange.builder().start(LocalDateTime.of(LocalDate.now(), LocalTime.of(17, 0)))
//                         .end(LocalDateTime.of(LocalDate.now(), LocalTime.of(19, 0))).build())));

//         List<RecurringAvailability> template = new ArrayList<>(Arrays.asList(
//                 RecurringAvailability.builder().day(DayOfWeek.MONDAY).times(times).tutor(tutor).build()));

//         List<LocalDate> exceptions = new ArrayList<>();

//         GenerateClassesDTO dto = GenerateClassesDTO.builder().template(template).exceptions(exceptions).tutor(tutor)
//                 .build();

//         doNothing().when(classService).save(any(Class.class));

//         List<Class> result = classesGeneratorService.generateClasses(dto);

//         LocalDate now = LocalDate.now();
//         LocalDate plusFourWeeks = now.plusWeeks(4);
//         Integer counter = 0;

//         for (LocalDate day = now; !day.isAfter(plusFourWeeks); day = day.plusDays(1)){
//                 if (day.getDayOfWeek() == DayOfWeek.MONDAY){
//                         counter ++;
//                 }
//         }

//         assertEquals(counter * 3, result.size());
//     }
// }
