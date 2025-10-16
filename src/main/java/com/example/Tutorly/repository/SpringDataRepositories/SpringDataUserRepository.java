package com.example.Tutorly.repository.SpringDataRepositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Tutorly.entity.User;

public interface SpringDataUserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
