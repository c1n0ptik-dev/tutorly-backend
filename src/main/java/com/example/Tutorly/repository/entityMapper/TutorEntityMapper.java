package com.example.Tutorly.repository.entityMapper;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.repository.entity.TutorEntity;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class TutorEntityMapper {
    private final SpecializationMapper specializationMapper;
    private final LanguageMapper languageMapper;

    public TutorEntity tutorToTutorEntity(Tutor tutor) {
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

    public Tutor tutorEntityToTutor(TutorEntity tutorEntity) {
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
                .specializations(tutorEntity.getSpecializations().stream().map(specializationMapper::entityToModel)
                        .collect(Collectors.toList()))
                .languages(tutorEntity.getLanguages().stream().map(languageMapper::entityToLanguage)
                        .collect(Collectors.toList()))
                .build();
    }
}