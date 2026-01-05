package com.example.Tutorly.repository.SpringDataRepositories;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.Tutorly.repository.entity.TutorEntity;

@Repository
public interface SpringDataTutorRepository
        extends JpaRepository<TutorEntity, Long>, JpaSpecificationExecutor<TutorEntity> {
    @Query(value = """
            SELECT
                COUNT(*) as totalTutors,
                COUNT(CASE WHEN tutor_status = 'PENDING' THEN 1 END) as pendingTutors,
                COUNT(CASE WHEN tutor_status = 'VERIFIED' THEN 1 END) as verifiedTutors
            FROM users
            WHERE user_type = 'TUTOR'
            """, nativeQuery = true)
    Map<String, Integer> getAdminDashboardData();

    TutorEntity findByEmail(String email);

    @Query(value = """
            SELECT MIN(hour_rate) AS minRate,
                MAX(hour_rate) AS maxRate
            FROM users
            WHERE user_type = 'TUTOR'
            """, nativeQuery = true)
    Map<String, Double> getMinMaxHourRate();

    @Query(value = """
            SELECT DISTINCT location
            FROM users
            WHERE user_type = 'TUTOR'
            """, nativeQuery = true)
    List<String> findAllUniqueCountries();

}
