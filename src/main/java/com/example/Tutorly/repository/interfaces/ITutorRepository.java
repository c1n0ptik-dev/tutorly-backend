package com.example.Tutorly.repository.interfaces;


import java.util.Optional;

import org.springframework.data.domain.Page;

import com.example.Tutorly.model.Tutor;

public interface ITutorRepository {
    void save(Tutor tutor);
    Page<Tutor> getTutorsPerPage(Integer pageNumber);
    Long count();
    Optional<Tutor> findById(Long id);
}