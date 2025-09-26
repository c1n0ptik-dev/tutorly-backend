package com.example.Tutorly.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.example.Tutorly.dto.tutor.TutorCreationDTO;
import com.example.Tutorly.dto.tutor.TutorResponseDTO;
import com.example.Tutorly.entity.Tutor;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TutorMapper {
    Tutor toTutor(TutorCreationDTO dto);
    TutorResponseDTO toResponseDTO(Tutor tutor);
}
