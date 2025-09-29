package com.example.Tutorly.service.interfaces;

import com.example.Tutorly.dto.tutor.TutorCreationDTO;
import com.example.Tutorly.dto.tutor.TutorResponseDTO;
import com.example.Tutorly.entity.Tutor;

public interface ITutorService {
  TutorResponseDTO registerAccount(TutorCreationDTO tutorDto);
  Tutor getTutorById (Long id);
}
