package com.example.Tutorly.repository;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.model.Tutor;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataUserRepository;
import com.example.Tutorly.repository.entity.TutorEntity;
import com.example.Tutorly.repository.entityMapper.TutorEntityMapper;
import com.example.Tutorly.repository.interfaces.ITutorRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class TutorRepository implements ITutorRepository {

    private final SpringDataUserRepository springDataUserRepository;
    private final TutorEntityMapper tutorEntityMapper;

    @Override
    public void save(Tutor tutor) {
        TutorEntity tutorEntity = tutorEntityMapper.tutorToTutorEntity(tutor);
        springDataUserRepository.save(tutorEntity);
    }
    
    @Override
    public void deleteAll() {
        springDataUserRepository.deleteAll();
    }
}
