package com.example.Tutorly.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import com.example.Tutorly.domain.Class;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataClassRepository;
import com.example.Tutorly.repository.entity.ClassEntity;
import com.example.Tutorly.repository.entityMapper.ClassEntityMapper;
import com.example.Tutorly.repository.interfaces.IClassRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class ClassRepository implements IClassRepository {
    private final SpringDataClassRepository springDataClassRepository;
    private final ClassEntityMapper classEntityMapper;

    @Override
    public Class save(Class generatedClass) {
        ClassEntity entity = classEntityMapper.toEntity(generatedClass);
        if (entity == null) {
            throw new IllegalArgumentException();
        }
        return classEntityMapper.toDomain(springDataClassRepository.save(entity));
    }

    @Override
    public Class findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException();
        }

        Class domain = classEntityMapper.toDomain(
                springDataClassRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Class not found with id: " + id)));
        return domain;
    }

    @Override
    public List<Class> saveAll(List<Class> classes) {
        List<ClassEntity> entities = classes.stream()
                .map(classEntityMapper::toEntity)
                .toList();

        List<ClassEntity> saved = springDataClassRepository.saveAll(entities);

        return saved.stream()
                .map(classEntityMapper::toDomain)
                .toList();
    }

    @Override
    public List<Class> getOverlappingClasses(LocalDate date, LocalDateTime starTime, LocalDateTime enDateTime,
            Long tutorId, Long bookedClassId) {
        return springDataClassRepository.findOverlappingClasses(date, tutorId, starTime, enDateTime, bookedClassId).stream()
                .map(classEntityMapper::toDomain).toList();
    }

    @Override
    public List<Class> findByLessonIdAndDateBetween(Long lessonId) {
        // LocalDate now = LocalDate.now();
        // LocalDate oneWeek = now.plusWeeks(1);

        // modify to limit to one week
        List<ClassEntity> classEntities = springDataClassRepository.findByLessonIdAndDateBetween(lessonId);
        return classEntities.stream().map(classEntityMapper::toDomain).toList();
    }

    @Override
    public Page<Class> getStudentBookings(Pageable page, Long studentId, String selectedTab) {
        Page<ClassEntity> entities = springDataClassRepository.findStudentBookings(studentId, selectedTab, page);

        return entities.map(classEntityMapper::toDomain);
    }
}
