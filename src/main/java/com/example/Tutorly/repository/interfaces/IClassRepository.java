package com.example.Tutorly.repository.interfaces;

import com.example.Tutorly.domain.Class;

public interface IClassRepository {

    Class save(Class generatedClass);

    Class getById(Long id);

}