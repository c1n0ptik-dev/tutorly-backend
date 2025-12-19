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

    public ClassEntity toEntity(Class domain) {
        if (domain == null)
            return null;

        return ClassEntity.builder()
                .id(domain.getId())
                .tutor(tutorEntityMapper.tutorToTutorEntity(domain.getTutor()))
                .student(domain.getStudent() != null ? studentEntityMapper.toEntity(domain.getStudent()) : null)
                .date(domain.getDate())
                .price(domain.getPrice())
                .startTime(domain.getStartTime())
                .endTime(domain.getEndTime())
                .status(domain.getStatus())
                .notes(domain.getNotes())
                .lessonId(domain.getLessonId())
                .lessonType(domain.getLessonType())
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
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .price(entity.getPrice())
                .status(entity.getStatus())
                .notes(entity.getNotes())
                .lessonId(entity.getLessonId())
                .lessonType(entity.getLessonType())
                .meetingLink(entity.getMeetingLink())
                .build();
    }
}
