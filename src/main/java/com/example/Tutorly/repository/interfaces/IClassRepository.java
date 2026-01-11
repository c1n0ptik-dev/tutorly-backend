package com.example.Tutorly.repository.interfaces;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.Tutorly.domain.Class;

public interface IClassRepository {

    Class save(Class generatedClass);

    Class findById(Long id);

    List<Class> saveAll(List<Class> classes);

    List<Class> getOverlappingClasses(LocalDate date, LocalDateTime starTime, LocalDateTime enDateTime, Long tutorId, Long bookedClassId);

    List<Class> findByLessonIdAndDateBetween(Long id);

    Page<Class> getStudentBookings(Pageable page, Long studentId, String selectedTab);

}