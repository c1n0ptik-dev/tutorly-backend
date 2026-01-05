package com.example.Tutorly.repository;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.domain.Specialization;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataSpecializationRepository;
import com.example.Tutorly.repository.entityMapper.SpecializationEntityMapper;
import com.example.Tutorly.repository.interfaces.ISpecializationRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class SpecializationRepository implements ISpecializationRepository {
    private final SpringDataSpecializationRepository specializationRepository;
    private final SpecializationEntityMapper specializationMapper;

    @Override
    public List<Specialization> getSpecializationsForTutors(List<Long> idList) {
        return specializationRepository.getSpecializations(idList).stream().map(
                specializationMapper::toModel)
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getAllUniqueSpecializations(){
        return specializationRepository.getAllUniqueSpecializations();
    }
}
