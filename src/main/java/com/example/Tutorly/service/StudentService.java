package com.example.Tutorly.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.TutorCardDTO;
import com.example.Tutorly.dto.request.TutorSearchFilter;
import com.example.Tutorly.dto.request.TutorFindDTO;
import com.example.Tutorly.model.Specialization;
import com.example.Tutorly.model.Tutor;
import com.example.Tutorly.repository.interfaces.ISpecializationRepository;
import com.example.Tutorly.repository.interfaces.ITutorRepository;
import com.example.Tutorly.service.interfaces.IStudentService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StudentService implements IStudentService {
        private final ITutorRepository tutorRepository;
        private final ISpecializationRepository specializationRepository;

        @Override
        public TutorFindDTO findTutorPage(Pageable page, TutorSearchFilter filters) {
                Page<Tutor> tutors = tutorRepository.getVerifiedTutorsPerPage(page, filters);
                List<TutorCardDTO> listTutorCards = buildTutorCardDTOs(tutors);
                TutorFindDTO data = TutorFindDTO.builder().tutors(listTutorCards).currentPage(page.getPageNumber())
                                .hasNext(tutors.hasNext())
                                .hasPrevious(tutors.hasPrevious()).totalElements(Math.toIntExact(tutorRepository.countVerifiedTutors(filters)))
                                .totalPages(tutors.getTotalPages()).build();

                return data;
        }

        private List<TutorCardDTO> buildTutorCardDTOs(Page<Tutor> tutors) {

                List<Long> ids = tutors.getContent().stream().map(tutor -> tutor.getId()).collect(Collectors.toList());
                Map<Long, List<String>> specializationsByTutor = getSpecializationsByTutor(ids);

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
                                                .build()).toList();
                return tutorCards;
        }

        private Map<Long, List<String>> getSpecializationsByTutor(List<Long> ids) {
                List<Specialization> specializations = specializationRepository.getSpecializationsForTutors(ids);

                Map<Long, List<String>> specializationsByTutor = specializations.stream()
                                .collect(Collectors.groupingBy(
                                                spec -> spec.getTutor().getId(),
                                                Collectors.mapping(Specialization::getSpecialization,
                                                                Collectors.toList())));
                return specializationsByTutor;
        }

}
