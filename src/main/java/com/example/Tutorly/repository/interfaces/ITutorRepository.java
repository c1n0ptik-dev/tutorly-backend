package com.example.Tutorly.repository.interfaces;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import com.example.Tutorly.domain.Language;
import com.example.Tutorly.domain.Specialization;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.request.AdminFilter;
import com.example.Tutorly.dto.request.TutorSearchFilter;

public interface ITutorRepository {
    void save(Tutor tutor);

    Page<Tutor> getTutorsPerPage(Pageable pageable, AdminFilter filter);

    Long count();

    Optional<Tutor> findById(Long id);

    Page<Tutor> getVerifiedTutorsPerPage(Pageable pageable, TutorSearchFilter filter);

    Long countVerifiedTutors(TutorSearchFilter filter);

    Map<String, Integer> getAdminDashboardAnalytics();

    Tutor findByUsername(String email);

    List<Specialization> getSpecializationPerTutor(Long tutorId);

    List<Language> getLanguagesPerTutor(Long tutorId);
}