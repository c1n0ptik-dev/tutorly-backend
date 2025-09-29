package com.example.Tutorly.repository;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.entity.Tutor;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataTutorRepository;
import com.example.Tutorly.repository.interfaces.Tutor.ITutorRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class TutorRepository implements ITutorRepository {

  private final SpringDataTutorRepository springDataTutorRepository;

  public Tutor save(Tutor tutor){
    return springDataTutorRepository.save(tutor);
  }

  public Tutor getById(Long id){
    return springDataTutorRepository.getReferenceById(id);
  }

}
