package com.example.Tutorly.service.interfaces;

import com.example.Tutorly.dto.TutorBookingDTO;

public interface ITutorManagmentService {

    TutorBookingDTO getTutorInfoForBooking(Long tutorId);

}