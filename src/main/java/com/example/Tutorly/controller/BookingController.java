package com.example.Tutorly.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.dto.PaymentSuccessfullDTO;
import com.example.Tutorly.dto.TutorBookingDTO;
import com.example.Tutorly.dto.response.ResponseLessonDTO;
import com.example.Tutorly.service.interfaces.IClassesManagmentService;
import com.example.Tutorly.service.interfaces.ILessonsManagmentService;
import com.example.Tutorly.service.interfaces.ITutorManagmentService;
import com.example.Tutorly.domain.Class;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/bookings")
public class BookingController {
    private final ILessonsManagmentService lessonsManagmentService;
    private final IClassesManagmentService classesManagmentService;
    private final ITutorManagmentService tutorManagmentService;

    @GetMapping("/{classId}")
    public ResponseEntity<PaymentSuccessfullDTO> getPostPaymentClassInformation(@PathVariable Long classId){
        PaymentSuccessfullDTO paymentSuccesfullDTO = classesManagmentService.getPostPaymentClassInformation(classId);
        return ResponseEntity.ok(paymentSuccesfullDTO);
    }

    @PatchMapping("/{classId}")
    public ResponseEntity<Class> bookTheClass(@PathVariable Long classId, Principal principal) {
        Class bookedClass = classesManagmentService.book(classId, principal);
        return ResponseEntity.ok(bookedClass);
    }

    @GetMapping("/lessons/{tutorId}")
    public ResponseEntity<List<ResponseLessonDTO>> getLessons(@PathVariable Long tutorId) {
        List<ResponseLessonDTO> getLessons = lessonsManagmentService.getLessonsPerTutor(tutorId);
        return ResponseEntity.ok(getLessons);
    }

    @GetMapping("/tutors/{tutorId}")
    public ResponseEntity<TutorBookingDTO> getTutorBooking(@PathVariable Long tutorId) {
        TutorBookingDTO tutor = tutorManagmentService.getTutorInfoForBooking(tutorId);
        return ResponseEntity.ok(tutor);
    }

    @GetMapping("/lessons/{lessonId}/classes")
    public ResponseEntity<List<ClassDTO>> getAvailiableClasses(@PathVariable Long lessonId) {
        List<ClassDTO> classes = classesManagmentService.getClassesPerLesson(lessonId);
        return ResponseEntity.ok(classes);
    }

}
