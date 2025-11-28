package com.example.Tutorly.repository.entityMapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.repository.entity.ClassEntity;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class ClassEntityMapper {
    private final TutorEntityMapper tutorEntityMapper;
    private final StudentEntityMapper studentEntityMapper;
    private final TimeRangeEntityMapper timeRangeEntityMapper;

    public ClassEntity toEntity(Class domain) {
        if (domain == null)
            return null;

        return ClassEntity.builder()
                .id(domain.getId())
                .tutor(tutorEntityMapper.tutorToTutorEntity(domain.getTutor()))
                .student(studentEntityMapper.toEntity(domain.getStudent()))
                .date(domain.getDate())
                .time(timeRangeEntityMapper.toEntity(domain.getTime()))
                .status(domain.getStatus())
                .notes(domain.getNotes())
                .meetingLink(domain.getMeetingLink())
                .build();
    }

    public Class toDomain(ClassEntity entity) {
        if (entity == null)
            return null;

        return Class.builder()
                .id(entity.getId())
                .tutor(tutorEntityMapper.tutorEntityToTutor(entity.getTutor()))
                .student(studentEntityMapper.toDomain(entity.getStudent()))
                .date(entity.getDate())
                .time(timeRangeEntityMapper.toDomain(entity.getTime()))
                .status(entity.getStatus())
                .notes(entity.getNotes())
                .meetingLink(entity.getMeetingLink())
                .build();
    }
}
