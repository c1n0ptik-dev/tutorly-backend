package com.example.Tutorly.service.classes;

import java.security.Principal;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.domain.Student;
import com.example.Tutorly.enums.ClassStatus;
import com.example.Tutorly.exception.ClassBookingException;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.core.UserService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BookingService {
    private final UserService userService;
    private final ClassService classService;

    public Class book(Long id, Principal principal) {
        Student student = (Student) userService.loadUserByUsername(principal.getName());
        Class loadedClass = classService.getById(id);

        if (!(loadedClass.getStatus() == ClassStatus.AVAILIABLE) || loadedClass.getStatus() == null)
            throw new ClassBookingException("Class cannot be booked.");

        loadedClass.setStudent(student);
        loadedClass.setStatus(ClassStatus.BOOKED);

        return classService.book(loadedClass);
    }
}
