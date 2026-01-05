package com.example.Tutorly.service.interfaces;

import com.example.Tutorly.dto.TutorBookingDTO;

public interface TutorManagementService {

    TutorBookingDTO getTutorInfoForBooking(Long tutorId);

}