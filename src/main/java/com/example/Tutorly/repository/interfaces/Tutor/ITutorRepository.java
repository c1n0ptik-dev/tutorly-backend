package com.example.Tutorly.repository.interfaces.Tutor;

import com.example.Tutorly.entity.Tutor;

public interface ITutorRepository {
    Tutor save(Tutor tutor);
    Tutor getById(Long id);
}
