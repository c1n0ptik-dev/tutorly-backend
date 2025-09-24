package com.example.Tutorly.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Tutorly.entity.Tutor;
import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.interfaces.ITutorService;

@Service
public class TutorService implements ITutorService {
    private final IUserRepository tutorRepository;

    public TutorService(IUserRepository tutorRepository){
        this.tutorRepository = tutorRepository;
    }

    public List<Tutor> register(Tutor tutor) {
        return tutorRepository.registerTutor(tutor);
    }
}
