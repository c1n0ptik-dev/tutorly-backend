package com.example.Tutorly.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import com.example.Tutorly.model.Tutor;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataTutorRepository;
import com.example.Tutorly.repository.entity.TutorEntity;
import com.example.Tutorly.repository.entityMapper.TutorEntityMapper;
import com.example.Tutorly.repository.interfaces.ITutorRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class TutorRepository implements ITutorRepository {

    private final SpringDataTutorRepository springDataTutorRepository;
    private final TutorEntityMapper tutorEntityMapper;

    @Override
    public void save(Tutor tutor) {
        TutorEntity tutorEntity = tutorEntityMapper.tutorToTutorEntity(tutor);
        springDataTutorRepository.save(tutorEntity);
    }

    @Override
    public Page<Tutor> getTutorsPerPage(Integer pageNumber){
        Integer perPage = 10;
        PageRequest pageRequest = PageRequest.of(pageNumber, perPage);
        Page<TutorEntity> page = springDataTutorRepository.findAll(pageRequest);

        return page.map(tutorEntityMapper::tutorEntityToTutor);
    }

    @Override
    public Long count(){
        return springDataTutorRepository.count();
    }

    @Override 
    public Optional<Tutor> findById(Long id){
        return springDataTutorRepository.findById(id).map(tutorEntityMapper::tutorEntityToTutor);
    }

}
