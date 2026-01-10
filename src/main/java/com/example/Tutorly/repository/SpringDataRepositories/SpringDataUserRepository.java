package com.example.Tutorly.repository.SpringDataRepositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Tutorly.repository.entity.UserEntity;

@Repository
public interface SpringDataUserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByEmail(String email);

    @Query(value = """
            SELECT user_type FROM users WHERE email = :email
            """, nativeQuery=true)
    String getRole(@RequestParam("email") String email);
}
