package com.example.Tutorly.service;

import com.example.Tutorly.dto.tutor.TutorCreationDTO;
import com.example.Tutorly.dto.tutor.TutorResponseDTO;
import com.example.Tutorly.entity.Tutor;
import com.example.Tutorly.mapper.TutorMapper;
import com.example.Tutorly.repository.interfaces.Tutor.ITutorRepository;
import com.example.Tutorly.service.interfaces.ITutorService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TutorService implements ITutorService {

  private final ITutorRepository tutorRepository;
  private final TutorMapper tutorMapper;

  public TutorResponseDTO registerAccount(TutorCreationDTO dto) {
    Tutor tutor = tutorMapper.toTutor(dto);

    // Set the hashed password here.
    tutor.setHashedPassword(dto.getPassword());

    tutorRepository.save(tutor);

    TutorResponseDTO responseDTO = tutorMapper.toResponseDTO(tutor);

    return responseDTO;
  }

  public Tutor getTutorById (Long id){
    return tutorRepository.getById(id);
  }
}
