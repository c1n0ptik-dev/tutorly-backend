package com.example.Tutorly.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.Tutorly.domain.Student;
import com.example.Tutorly.dto.StudentBookingCardDTO;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.core.StudentService;
import com.example.Tutorly.service.interfaces.StudentBookingsService;
import com.example.Tutorly.service.mapper.ClassMapper;
import com.example.Tutorly.domain.Class;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StudentBookingsServiceImpl implements StudentBookingsService {
    private final ClassService classService;
    private final StudentService studentService;
    private final ClassMapper classMapper;

    @Override
    public Page<StudentBookingCardDTO> getStudentBookings(Pageable page, String email, String selectedTab) {
        Student student = studentService.findByEmail(email);
        Long studentId = student.getId();
        Page<Class> classes = classService.getStudentBookings(page, studentId, selectedTab);
        Page<StudentBookingCardDTO> bookings = classes.map(classMapper::toStudentBookingCardDTO);
        return bookings;
    }

}
