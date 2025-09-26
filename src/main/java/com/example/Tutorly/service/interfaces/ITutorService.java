package com.example.Tutorly.service.interfaces;

import com.example.Tutorly.dto.tutor.TutorCreationDTO;
import com.example.Tutorly.dto.tutor.TutorResponseDTO;

public interface ITutorService {
  TutorResponseDTO registerAccount(TutorCreationDTO tutorDto);
}
