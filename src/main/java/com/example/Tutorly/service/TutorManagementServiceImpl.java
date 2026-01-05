package com.example.Tutorly.service;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.TutorBookingDTO;
import com.example.Tutorly.service.core.TutorService;
import com.example.Tutorly.service.interfaces.TutorManagementService;
import com.example.Tutorly.service.mapper.TutorMapper;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TutorManagementServiceImpl implements TutorManagementService {
    private final TutorService tutorService;
    private final TutorMapper tutorMapper;

    @Override
    public TutorBookingDTO getTutorInfoForBooking(Long tutorId) {
        Tutor tutor = tutorService.findById(tutorId);

        return tutorMapper.toTutorBookingDTO(tutor);
    }
}
