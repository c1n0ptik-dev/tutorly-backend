package com.example.Tutorly.repository;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.entity.Tutor;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataUserRepository;
import com.example.Tutorly.repository.interfaces.ITutorRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class TutorRepository implements ITutorRepository {

    private final SpringDataUserRepository springDataUserRepository;

    @Override
    public void save(Tutor tutor){
        springDataUserRepository.save(tutor);
    }
}
