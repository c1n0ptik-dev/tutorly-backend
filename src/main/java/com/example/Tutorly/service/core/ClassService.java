package com.example.Tutorly.service.core;

import org.springframework.stereotype.Service;

import com.example.Tutorly.repository.interfaces.IClassRepository;

import lombok.AllArgsConstructor;

import com.example.Tutorly.domain.Class;

@Service
@AllArgsConstructor
public class ClassService {
    private IClassRepository classRepository;

    public void save(Class saveClass) {
        classRepository.save(saveClass);
    };

    public Class getById(Long id) {
        return classRepository.getById(id);
    };

    public Class book(Class classToSave) {
        return classRepository.save(classToSave);
    }
}
