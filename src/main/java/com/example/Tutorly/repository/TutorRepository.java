package com.example.Tutorly.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

import com.example.Tutorly.domain.Language;
import com.example.Tutorly.domain.Specialization;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.dto.request.AdminFilterDTO;
import com.example.Tutorly.dto.request.TutorFiltersDTO;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataTutorRepository;
import com.example.Tutorly.repository.entity.LanguageEntity;
import com.example.Tutorly.repository.entity.SpecializationEntity;
import com.example.Tutorly.repository.entity.TutorEntity;
import com.example.Tutorly.repository.entityMapper.LanguageEntityMapper;
import com.example.Tutorly.repository.entityMapper.SpecializationEntityMapper;
import com.example.Tutorly.repository.entityMapper.TutorEntityMapper;
import com.example.Tutorly.repository.interfaces.ITutorRepository;
import com.example.Tutorly.specification.AdminSpecification;
import com.example.Tutorly.specification.TutorSpecification;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class TutorRepository implements ITutorRepository {

    private final SpringDataTutorRepository springDataTutorRepository;
    private final TutorEntityMapper tutorEntityMapper;
    private final SpecializationEntityMapper specializationMapper;
    private final LanguageEntityMapper languageEntityMapper;

    @Override
    public void save(Tutor tutor) {
        TutorEntity tutorEntity = tutorEntityMapper.tutorToTutorEntity(tutor);
        springDataTutorRepository.save(tutorEntity);
    }

    @Override
    public Page<Tutor> getTutorsPerPage(Pageable pageable, AdminFilterDTO filter) {
        Specification<TutorEntity> predicates = AdminSpecification.filter(filter);
        Page<TutorEntity> page = springDataTutorRepository.findAll(predicates, pageable);

        return page.map(tutorEntityMapper::tutorEntityToTutor);
    }

    @Override
    public Long count() {
        return springDataTutorRepository.count();
    }

    @Override
    public Tutor findById(Long id) {
        TutorEntity tutorEntity = springDataTutorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Not found"));
        return tutorEntityMapper.tutorEntityToTutor(tutorEntity);
    }

    @Override
    public Page<Tutor> getVerifiedTutorsPerPage(Pageable pageable, TutorFiltersDTO filter) {
        Specification<TutorEntity> predicates = TutorSpecification.filter(filter);
        Page<TutorEntity> page = springDataTutorRepository.findAll(predicates, pageable);

        return page.map(tutorEntityMapper::tutorEntityToTutor);
    }

    @Override
    public Long countVerifiedTutors(TutorFiltersDTO filter) {
        Specification<TutorEntity> predicates = TutorSpecification.filter(filter);
        return springDataTutorRepository.count(predicates);
    }

    @Override
    public Map<String, Integer> getAdminDashboardAnalytics() {
        return springDataTutorRepository.getAdminDashboardData();
    }

    @Override
    public Tutor findByUsername(String email) {
        TutorEntity entity = springDataTutorRepository.findByEmail(email);
        return tutorEntityMapper.tutorEntityToTutor(entity);
    }

    @Override
    public List<Specialization> getSpecializationPerTutor(Long tutorId) {
        TutorEntity entity = springDataTutorRepository.findById(tutorId)
                .orElseThrow(() -> new IllegalArgumentException());
        List<SpecializationEntity> specializationEntities = entity.getSpecializations();
        return specializationEntities.stream().map(specializationMapper::toModel).toList();
    }

    @Override
    public List<Language> getLanguagesPerTutor(Long tutorId) {
        TutorEntity entity = springDataTutorRepository.findById(tutorId)
                .orElseThrow(() -> new IllegalArgumentException());

        List<LanguageEntity> languages = entity.getLanguages();
        return languages.stream().map(languageEntityMapper::toModel).toList();
    }

    @Override
    public Map<String, Double> getMinMaxHourRate() {
        return springDataTutorRepository.getMinMaxHourRate();
    }

    @Override
    public List<String> getAllUniqueCountries() {
        return springDataTutorRepository.findAllUniqueCountries();
    }

}
