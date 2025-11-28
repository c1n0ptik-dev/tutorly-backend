package com.example.Tutorly.repository.entityMapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.Specialization;
import com.example.Tutorly.repository.entity.SpecializationEntity;

@Component
public class SpecializationMapper {
    public Specialization entityToModel(SpecializationEntity entity) {
        if (entity == null) {
            return null;
        }

        return Specialization.builder().id(entity.getId()).specialization(entity.getSpecialization())
                .tutor(entity.getTutor()).updatedAt(entity.getUpdatedAt()).build();
    }
}
