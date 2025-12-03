package com.example.Tutorly.unit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.security.Principal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.ActiveProfiles;

import com.example.Tutorly.domain.TimeRange;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.enums.ClassStatus;
import com.example.Tutorly.exception.ClassBookingException;
import com.example.Tutorly.service.classes.BookingService;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.core.UserService;
import com.example.Tutorly.domain.Class;
import com.example.Tutorly.domain.Student;

@ActiveProfiles("test")
@ExtendWith(MockitoExtension.class)
public class BookClassTests {
        @Mock
        private UserService userService;

        @Mock
        private ClassService classService;

        @InjectMocks
        private BookingService bookingService;

        @Test
        public void book_validRequest_shouldReturnBookedClass() {
                Class availableClass = Class.builder()
                                .id(1L)
                                .tutor(Tutor.builder().id(2L).fullName("John Doe").email("john@example.com")
                                                .password("secret").build())
                                .student(null)
                                .date(LocalDate.now())
                                .time(TimeRange.builder()
                                                .start(LocalDate.now().atTime(10, 0))
                                                .end(LocalDate.now().atTime(11, 0))
                                                .build())
                                .status(ClassStatus.AVAILIABLE)
                                .notes(null)
                                .meetingLink(null)
                                .build();

                Student student = Student.builder()
                                .id(1L)
                                .fullName("Jane Doe")
                                .email("jane@example.com")
                                .password("password123")
                                .build();

                Principal principal = () -> "jane@example.com";

                when(userService.loadUserByUsername(anyString())).thenReturn(student);
                when(classService.getById(1L)).thenReturn(availableClass);
                when(classService.book(any(Class.class))).thenAnswer(invocation -> invocation.getArgument(0));

                Class bookedClass = bookingService.book(1L, principal);

                assertEquals(ClassStatus.BOOKED, bookedClass.getStatus());
                assertEquals(student, bookedClass.getStudent());
        }

        @Test
        public void book_invalidRequest_shouldThrowException() {
                Class availableClass = Class.builder()
                                .id(1L)
                                .tutor(Tutor.builder().id(2L).fullName("John Doe").email("john@example.com")
                                                .password("secret").build())
                                .student(null)
                                .date(LocalDate.now())
                                .time(TimeRange.builder()
                                                .start(LocalDate.now().atTime(10, 0))
                                                .end(LocalDate.now().atTime(11, 0))
                                                .build())
                                .status(ClassStatus.BOOKED)
                                .notes(null)
                                .meetingLink(null)
                                .build();

                Student student = Student.builder()
                                .id(1L)
                                .fullName("Jane Doe")
                                .email("jane@example.com")
                                .password("password123")
                                .build();

                Principal principal = () -> "jane@example.com";

                when(userService.loadUserByUsername(anyString())).thenReturn(student);
                when(classService.getById(1L)).thenReturn(availableClass);

                assertThrows(ClassBookingException.class, () -> bookingService.book(1L, principal));
        }

}
