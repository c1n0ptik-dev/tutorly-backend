package com.example.Tutorly.service.interfaces;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.Tutorly.dto.StudentBookingCardDTO;

public interface StudentBookingsService {

    Page<StudentBookingCardDTO> getStudentBookings(Pageable page, String email, String selectedTab);

}