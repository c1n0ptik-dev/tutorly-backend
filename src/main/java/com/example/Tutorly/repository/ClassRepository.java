package com.example.Tutorly.repository;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataClassRepository;
import com.example.Tutorly.repository.entity.ClassEntity;
import com.example.Tutorly.repository.entityMapper.ClassEntityMapper;
import com.example.Tutorly.repository.interfaces.IClassRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class ClassRepository implements IClassRepository {
    private final SpringDataClassRepository springDataClassRepository;
    private final ClassEntityMapper classEntityMapper;

    @Override
    public Class save(Class generatedClass) {
        ClassEntity entity = classEntityMapper.toEntity(generatedClass);
        return classEntityMapper.toDomain(springDataClassRepository.save(entity));
    }

    @Override
    public Class getById(Long id) {
        Class domain = classEntityMapper.toDomain(
                springDataClassRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Class not found with id: " + id)));
        return domain;
    }
}
