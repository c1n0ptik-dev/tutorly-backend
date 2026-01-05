package com.example.Tutorly.repository.interfaces;

import java.util.List;

import com.example.Tutorly.domain.Specialization;

public interface ISpecializationRepository {

    List<Specialization> getSpecializationsForTutors(List<Long> idList);
    List<String> getAllUniqueSpecializations();
}