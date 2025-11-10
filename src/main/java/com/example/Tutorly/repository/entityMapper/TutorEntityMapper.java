package com.example.Tutorly.repository.entityMapper;


import java.time.LocalDateTime;

import org.mapstruct.Mapper;

import com.example.Tutorly.model.Tutor;
import com.example.Tutorly.repository.entity.TutorEntity;

@Mapper(componentModel = "spring")
public interface TutorEntityMapper {

    default TutorEntity tutorToTutorEntity(Tutor tutor) {
        if (tutor == null)
            return null;

        return TutorEntity.builder()
                .id(tutor.getId())
                .fullName(tutor.getFullName())
                .email(tutor.getEmail())
                .password(tutor.getPassword())
                .photoUrl(tutor.getPhotoUrl())
                .lastLogin(tutor.getLastLogin())
                .createdAt( tutor.getCreatedAt() != null ? tutor.getCreatedAt() : LocalDateTime.now())
                .description(tutor.getDescription())
                .level(tutor.getLevel())
                .location(tutor.getLocation())
                .timeZone(tutor.getTimeZone())
                .hourRate(tutor.getHourRate())
                .rating(tutor.getRating())
                .numberOfClasses(tutor.getNumberOfClasses())
                .certificationUrl(tutor.getCertificationUrl())
                .accountStatus(tutor.getAccountStatus())
                .build();
    }
}
