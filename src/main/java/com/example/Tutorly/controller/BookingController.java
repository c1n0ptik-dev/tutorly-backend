package com.example.Tutorly.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.dto.PaymentSuccessfulDTO;
import com.example.Tutorly.dto.TutorBookingDTO;
import com.example.Tutorly.dto.response.LessonResponseDTO;
import com.example.Tutorly.service.interfaces.ClassesManagementService;
import com.example.Tutorly.service.interfaces.LessonsManagementService;
import com.example.Tutorly.service.interfaces.TutorManagementService;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/bookings")
public class BookingController {
    private final LessonsManagementService lessonsManagementService;
    private final ClassesManagementService classesManagementService;
    private final TutorManagementService tutorManagementService;

    @GetMapping("/{classId}/")
    public ResponseEntity<PaymentSuccessfulDTO> getPostPaymentClassInformation(@PathVariable Long classId) {
        PaymentSuccessfulDTO paymentSuccesfulDTO = classesManagementService.getPostPaymentClassInfo(classId);
        return ResponseEntity.ok(paymentSuccesfulDTO);
    }

    @GetMapping("/lessons/{tutorId}")
    public ResponseEntity<List<LessonResponseDTO>> getLessons(@PathVariable Long tutorId) {
        List<LessonResponseDTO> getLessons = lessonsManagementService.getLessonsPerTutor(tutorId);
        return ResponseEntity.ok(getLessons);
    }

    @GetMapping("/tutors/{tutorId}")
    public ResponseEntity<TutorBookingDTO> getTutorBooking(@PathVariable Long tutorId) {
        TutorBookingDTO tutor = tutorManagementService.getTutorInfoForBooking(tutorId);
        return ResponseEntity.ok(tutor);
    }

    @GetMapping("/lessons/{lessonId}/classes")
    public ResponseEntity<List<ClassDTO>> getAvailiableClasses(@PathVariable Long lessonId) {
        List<ClassDTO> classes = classesManagementService.getClassesByLesson(lessonId);
        return ResponseEntity.ok(classes);
    }

}
