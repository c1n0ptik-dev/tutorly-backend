package com.example.Tutorly.repository.interfaces;

import java.util.Optional;

import com.example.Tutorly.entity.User;

public interface IUserRepository {
    Optional<User> findByEmail(String email);
}
