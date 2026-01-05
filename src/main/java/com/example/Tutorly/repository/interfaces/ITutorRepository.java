package com.example.Tutorly.repository.interfaces;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import com.example.Tutorly.domain.Language;
import com.example.Tutorly.domain.Specialization;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.request.AdminFilterDTO;
import com.example.Tutorly.dto.request.TutorFiltersDTO;

public interface ITutorRepository {
    void save(Tutor tutor);

    Page<Tutor> getTutorsPerPage(Pageable pageable, AdminFilterDTO filter);

    Long count();

    Tutor findById(Long id);

    Page<Tutor> getVerifiedTutorsPerPage(Pageable pageable, TutorFiltersDTO filter);

    Long countVerifiedTutors(TutorFiltersDTO filter);

    Map<String, Integer> getAdminDashboardAnalytics();

    Tutor findByUsername(String email);

    List<Specialization> getSpecializationPerTutor(Long tutorId);

    List<Language> getLanguagesPerTutor(Long tutorId);

    Map<String, Double> getMinMaxHourRate();

    List<String> getAllUniqueCountries();
}