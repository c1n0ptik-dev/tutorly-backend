package com.example.Tutorly.repository.SpringDataRepositories;

import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.Tutorly.repository.entity.UserEntity;

@Repository
public interface SpringDataUserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByEmail(String email);

    @Query(value = """
            SELECT
                COUNT(*) as totalTutors,
                COUNT(CASE WHEN account_status = 'PENDING' THEN 1 END) as pendingTutors,
                COUNT(CASE WHEN account_status = 'VERIFIED' THEN 1 END) as verifiedTutors
            FROM users
            WHERE user_type = 'TUTOR'
            """, nativeQuery = true)
    Map<String,Integer> getAdminDashboardData();
}
