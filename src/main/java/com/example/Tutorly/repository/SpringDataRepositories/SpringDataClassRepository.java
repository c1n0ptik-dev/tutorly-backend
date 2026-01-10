package com.example.Tutorly.repository.SpringDataRepositories;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Tutorly.repository.entity.ClassEntity;

@Repository
public interface SpringDataClassRepository extends JpaRepository<ClassEntity, Long> {

        @Query("""
                            SELECT c FROM ClassEntity c
                            WHERE c.tutor.id = :tutorId
                              AND c.date = :date
                              AND c.startTime < :endTime
                              AND c.endTime > :startTime
                        """)
        List<ClassEntity> findOverlappingClasses(
                        @Param("date") LocalDate date,
                        @Param("tutorId") Long tutorId,
                        @Param("startTime") LocalDateTime startTime,
                        @Param("endTime") LocalDateTime endTime);

        @Query("""
                            SELECT c FROM ClassEntity c
                            WHERE c.lessonId = :lessonId
                            AND c.status = com.example.Tutorly.enums.ClassStatus.AVAILIABLE

                        """)

        List<ClassEntity> findByLessonIdAndDateBetween(
                        @Param("lessonId") Long lessonId);
        // @Param("startDate") LocalDate startDate,
        // @Param("endDate") LocalDate endDate);
        // AND c.date BETWEEN :startDate AND :endDate

        @Query(value = """
                        SELECT * FROM class WHERE student_id = :studentId
                        """, nativeQuery = true)
        Page<ClassEntity> findStudentBookings(@RequestParam("studentId") Long studentId, Pageable pageable);
}
