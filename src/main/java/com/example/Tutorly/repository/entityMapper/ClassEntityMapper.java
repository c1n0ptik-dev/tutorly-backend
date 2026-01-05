package com.example.Tutorly.repository.entityMapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.domain.Student;
import com.example.Tutorly.domain.Tutor;
import com.example.Tutorly.repository.StudentRepository;
import com.example.Tutorly.repository.TutorRepository;
import com.example.Tutorly.repository.entity.ClassEntity;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class ClassEntityMapper {
    private final TutorEntityMapper tutorEntityMapper;
    private final StudentEntityMapper studentEntityMapper;

    private final TutorRepository tutorRepository;
    private final StudentRepository studentRepository;

    public ClassEntity toEntity(Class domain) {
        if (domain == null)
            return null;

        return ClassEntity.builder()
                .id(domain.getId())
                .tutor(tutorEntityMapper.tutorToTutorEntity(domain.getTutor()))
                .student(studentEntityMapper.toEntity(domain.getStudent()))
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

        Student student = null;
        if (entity.getStudent() != null) {
            student = studentRepository.findById(entity.getStudent().getId());
        }

        Tutor tutor = null;
        if (entity.getTutor() != null) {
            tutor = tutorRepository.findById(entity.getTutor().getId());
        }

        return Class.builder()
                .id(entity.getId())
                .tutor(tutor)
                .student(student)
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
