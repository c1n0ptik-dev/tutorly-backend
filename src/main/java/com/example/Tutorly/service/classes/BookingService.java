package com.example.Tutorly.service.classes;

import java.security.Principal;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.domain.Student;
import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.enums.ClassStatus;
import com.example.Tutorly.exception.ClassBookingException;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.core.UserService;
import com.example.Tutorly.service.mapper.ClassMapper;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BookingService {
    private final UserService userService;
    private final ClassService classService;
    private final RemoveOverlapping removeOverlapping;
    private final ClassMapper classMapper;

    public Class book(Long classId, Principal principal) {
        Student student = (Student) userService.loadUserByUsername(principal.getName());
        Class loadedClass = classService.getById(classId);

        if (!(loadedClass.getStatus() == ClassStatus.AVAILIABLE) || loadedClass.getStatus() == null)
            throw new ClassBookingException("Class cannot be booked.");

        loadedClass.setStudent(student);
        loadedClass.setStatus(ClassStatus.BOOKED);

        ClassDTO classDTO = classMapper.toDTO(loadedClass);
        removeOverlapping.remove(classDTO);

        return classService.save(loadedClass);
    }
}
