package com.example.Tutorly.service.admin;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.enums.TutorStatus;
import com.example.Tutorly.service.core.TutorService;
import com.example.Tutorly.service.mapper.TutorMapper;
import com.example.Tutorly.service.notifications.TutorNotificationService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ChangeStatusService {
    private final TutorService tutorService;
    private final TutorMapper tutorMapper;
    private final TutorNotificationService tutorNotificationService;

    public TutorDTO updateTutorStatus(Long id, String statusString) {
        TutorStatus status = TutorStatus.valueOf(statusString);
        Tutor tutor = tutorService.findById(id);

        if (tutor.getAccountStatus() == status) {
            throw new IllegalArgumentException("Tutor already has status: " + id);
        }

        if (status == TutorStatus.VERIFIED && tutor.getCertificationUrl().equals(null)) {
            throw new IllegalArgumentException("Tutor without document cannot be verified.");
        }

        if (status == TutorStatus.VERIFIED){
            tutorNotificationService.sendRegistrationCompletedEmail(tutor);
        }

        tutor.setAccountStatus(status);
        tutorService.save(tutor);

        return tutorMapper.toTutorDTO(tutor);
    }
}
