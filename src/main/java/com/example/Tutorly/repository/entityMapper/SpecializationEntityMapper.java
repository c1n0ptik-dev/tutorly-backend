package com.example.Tutorly.repository.entityMapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.Specialization;
import com.example.Tutorly.repository.entity.SpecializationEntity;

@Component
public class SpecializationEntityMapper {
    public Specialization toModel(SpecializationEntity entity) {
        if (entity == null) {
            return null;
        }

        return Specialization.builder().id(entity.getId()).specialization(entity.getSpecialization())
                .tutor(entity.getTutor()).updatedAt(entity.getUpdatedAt()).build();
    }

    public SpecializationEntity toEntity(Specialization model) {
        if (model == null) {
            return null;
        }

        return SpecializationEntity.builder().id(model.getId()).specialization(model.getSpecialization())
                .tutor(model.getTutor()).updatedAt(model.getUpdatedAt()).build();
    }
}
