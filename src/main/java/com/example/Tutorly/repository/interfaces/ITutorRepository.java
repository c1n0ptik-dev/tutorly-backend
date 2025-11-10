package com.example.Tutorly.repository.interfaces;

import com.example.Tutorly.model.Tutor;

public interface ITutorRepository {
    void save(Tutor tutor);

    void deleteAll();
}