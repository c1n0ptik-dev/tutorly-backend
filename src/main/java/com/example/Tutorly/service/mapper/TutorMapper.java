package com.example.Tutorly.service.mapper;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.Language;
import com.example.Tutorly.domain.Specialization;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.TutorBookingDTO;
import com.example.Tutorly.dto.TutorCardDTO;
import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.dto.request.TutorSignUpAuthRequest;
import com.example.Tutorly.service.core.TutorService;
import com.example.Tutorly.service.core.TutorSpecializationService;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class TutorMapper {

        private final TutorSpecializationService tutorSpecializationService;
        private final TutorService tutorService;

        public Tutor toTutor(TutorSignUpAuthRequest tutor) {
                return Tutor.builder().fullName(tutor.getFullName()).email(tutor.getEmail())
                                .password(tutor.getPassword())
                                .level(tutor.getLevel()).build();
        }

        public TutorDTO toTutorDTO(Tutor tutor) {
                return TutorDTO.builder()
                                .id(tutor.getId())
                                .fullName(tutor.getFullName())
                                .email(tutor.getEmail())
                                .photoUrl(tutor.getPhotoUrl())
                                .description(tutor.getDescription())
                                .level(tutor.getLevel())
                                .location(tutor.getLocation())
                                .timeZone(tutor.getTimeZone())
                                .hourRate(tutor.getHourRate())
                                .rating(tutor.getRating())
                                .numberOfClasses(tutor.getNumberOfClasses())
                                .certificationUrl(tutor.getCertificationUrl())
                                .accountStatus(tutor.getAccountStatus().name())
                                .createdAt(tutor.getCreatedAt())
                                .build();
        }

        public List<TutorCardDTO> toTutorCardDTO(Page<Tutor> tutors) {
                List<Long> ids = tutors.getContent().stream().map(tutor -> tutor.getId()).collect(Collectors.toList());
                Map<Long, List<String>> specializationsByTutor = tutorSpecializationService
                                .getSpecializationsByTutor(ids);

                List<TutorCardDTO> tutorCards = tutors.stream()
                                .<TutorCardDTO>map(tutor -> TutorCardDTO.builder()
                                                .id(tutor.getId())
                                                .fullName(tutor.getFullName())
                                                .photo(tutor.getPhotoUrl())
                                                .level(tutor.getLevel())
                                                .length(tutor.getClassLength() == null ? 0 : tutor.getClassLength())
                                                .description(tutor.getDescription())
                                                .price(tutor.getHourRate())
                                                .rating(tutor.getRating() == null ? 0 : tutor.getRating())
                                                .numberReviews(tutor.getReviewCount() == null ? 0
                                                                : tutor.getReviewCount())
                                                .numberStudents(tutor.getStudentCount() == null ? 0
                                                                : tutor.getStudentCount())
                                                .numberLessons(tutor.getNumberOfClasses() == null ? 0
                                                                : tutor.getNumberOfClasses())
                                                .specializations(specializationsByTutor.get(tutor.getId()))
                                                .build())
                                .toList();
                return tutorCards;
        }

        public TutorBookingDTO toTutorBookingDTO(Tutor tutor) {
                if (tutor == null)
                        return null;

                List<Language> lanuages = tutorService.getLanguagesPerTutor(tutor.getId());
                List<Specialization> specializations = tutorService.getSpecializationsPerTutor(tutor.getId());

                return TutorBookingDTO.builder()
                                .id(tutor.getId())
                                .fullName(tutor.getFullName())
                                .description(tutor.getDescription())
                                .photo(tutor.getPhotoUrl())
                                .level(tutor.getLevel())
                                .rating(tutor.getRating() != null ? tutor.getRating() : 0)
                                .numberReviews(tutor.getReviewCount() != null ? tutor.getReviewCount() : 0)
                                .numberStudents(tutor.getStudentCount() != null ? tutor.getStudentCount() : 0)
                                .numberLessons(tutor.getNumberOfClasses() != null ? tutor.getNumberOfClasses() : 0)
                                .specializations(specializations)
                                .languages(lanuages)
                                .build();
        }
}
