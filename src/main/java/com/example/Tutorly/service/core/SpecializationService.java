package com.example.Tutorly.service.core;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Specialization;
import com.example.Tutorly.repository.interfaces.ISpecializationRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SpecializationService {

    private final ISpecializationRepository specializationRepository;

    public Map<Long, List<String>> getSpecializationsByTutor(List<Long> ids) {
        List<Specialization> specializations = specializationRepository.getSpecializationsForTutors(ids);

        Map<Long, List<String>> specializationsByTutor = specializations.stream()
                .collect(Collectors.groupingBy(
                        spec -> spec.getTutor().getId(),
                        Collectors.mapping(Specialization::getSpecialization,
                                Collectors.toList())));
        return specializationsByTutor;
    }

    public List<String> getAllSpecializations(){
        return specializationRepository.getAllUniqueSpecializations();
    }
}
