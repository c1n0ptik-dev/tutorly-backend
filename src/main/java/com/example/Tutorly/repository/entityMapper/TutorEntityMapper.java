package com.example.Tutorly.repository.entityMapper;


import java.time.LocalDateTime;

import org.mapstruct.Mapper;

import com.example.Tutorly.model.Tutor;
import com.example.Tutorly.repository.entity.TutorEntity;

@Mapper(componentModel = "spring")
public interface TutorEntityMapper {

    default TutorEntity tutorToTutorEntity(Tutor tutor) {
        if (tutor == null) {
            return null;
        }

        return TutorEntity.builder()
                .id(tutor.getId())
                .fullName(tutor.getFullName())
                .email(tutor.getEmail())
                .password(tutor.getPassword())
                .photoUrl(tutor.getPhotoUrl())
                .lastLogin(tutor.getLastLogin())
                .createdAt(tutor.getCreatedAt() != null ? tutor.getCreatedAt() : LocalDateTime.now())
                .description(tutor.getDescription())
                .classLength(tutor.getClassLength())
                .level(tutor.getLevel())
                .location(tutor.getLocation())
                .timeZone(tutor.getTimeZone())
                .hourRate(tutor.getHourRate())
                .rating(tutor.getRating())
                .reviewCount(tutor.getReviewCount())
                .studentCount(tutor.getStudentCount())
                .numberOfClasses(tutor.getNumberOfClasses())
                .certificationUrl(tutor.getCertificationUrl())
                .accountStatus(tutor.getAccountStatus())
                .build();
    }

    default Tutor tutorEntityToTutor(TutorEntity tutorEntity) {
        if (tutorEntity == null) {
            return null;
        }

        return Tutor.builder()
                .id(tutorEntity.getId())
                .fullName(tutorEntity.getFullName())
                .email(tutorEntity.getEmail())
                .password(tutorEntity.getPassword())
                .photoUrl(tutorEntity.getPhotoUrl())
                .lastLogin(tutorEntity.getLastLogin())
                .createdAt(tutorEntity.getCreatedAt())
                .description(tutorEntity.getDescription())
                .classLength(tutorEntity.getClassLength())
                .level(tutorEntity.getLevel())
                .location(tutorEntity.getLocation())
                .timeZone(tutorEntity.getTimeZone())
                .hourRate(tutorEntity.getHourRate())
                .rating(tutorEntity.getRating())
                .reviewCount(tutorEntity.getReviewCount())
                .studentCount(tutorEntity.getStudentCount())
                .numberOfClasses(tutorEntity.getNumberOfClasses())
                .certificationUrl(tutorEntity.getCertificationUrl())
                .accountStatus(tutorEntity.getAccountStatus())
                .build();
    }
}