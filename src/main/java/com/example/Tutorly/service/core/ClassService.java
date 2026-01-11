package com.example.Tutorly.service.core;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.Tutorly.repository.interfaces.IClassRepository;
import lombok.AllArgsConstructor;
import com.example.Tutorly.domain.Class;

@Service
@AllArgsConstructor
public class ClassService {

    private final IClassRepository classRepository;

    public Class save(Class saveClass) {
        return classRepository.save(saveClass);
    };

    public Class getById(Long id) {
        return classRepository.findById(id);
    };

    public List<Class> saveListClasses(List<Class> classes) {
        return classRepository.saveAll(classes);
    }

    public List<Class> getOverlappingClasses(LocalDate date, LocalDateTime startTime, LocalDateTime endTime,
            Long tutorId, Long bookedClassId) {
        return classRepository.getOverlappingClasses(date, startTime, endTime, tutorId, bookedClassId);
    }

    public List<Class> getAvailiableClassesPerLesson(Long lessonId) {
        return classRepository.findByLessonIdAndDateBetween(lessonId);
    }

    public Page<Class> getStudentBookings(Pageable page, Long studentId, String selectedTab) {
        return classRepository.getStudentBookings(page, studentId, selectedTab);
    }
}
