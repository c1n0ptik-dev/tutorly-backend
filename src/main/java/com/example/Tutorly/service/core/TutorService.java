package com.example.Tutorly.service.core;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Language;
import com.example.Tutorly.domain.Specialization;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.request.AdminFilter;
import com.example.Tutorly.dto.request.TutorSearchFilter;
import com.example.Tutorly.exception.UserNotFoundException;
import com.example.Tutorly.repository.interfaces.ITutorRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TutorService {
    private final ITutorRepository tutorRepository;

    public void save(Tutor tutor) {
        tutorRepository.save(tutor);
    }

    public Page<Tutor> getVerifiedTutorsPerPage(Pageable page, TutorSearchFilter filters) {
        return tutorRepository.getVerifiedTutorsPerPage(page, filters);
    }

    public Long countVerifiedTutors(TutorSearchFilter filters) {
        return tutorRepository.countVerifiedTutors(filters);
    }

    public Map<String, Integer> getAdminDashboardAnalytics() {
        return tutorRepository.getAdminDashboardAnalytics();
    }

    public Page<Tutor> getTutorsPerPage(Pageable page, AdminFilter filters) {
        return tutorRepository.getTutorsPerPage(page, filters);
    }

    public Tutor findById(Long id) {
        return tutorRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Tutor not found: " + id));
    }

    public Tutor loadByUsername(String username) {
        return tutorRepository.findByUsername(username);
    }

    public List<Specialization> getSpecializationsPerTutor(Long tutorId) {
        return tutorRepository.getSpecializationPerTutor(tutorId);
    }

    public List<Language> getLanguagesPerTutor(Long tutorId) {
        return tutorRepository.getLanguagesPerTutor(tutorId);
    }
}
