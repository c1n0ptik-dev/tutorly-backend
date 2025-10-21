package com.example.Tutorly.repository.SpringDataRepositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Tutorly.repository.entity.UserEntity;

public interface SpringDataUserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByEmail(String email);
}
