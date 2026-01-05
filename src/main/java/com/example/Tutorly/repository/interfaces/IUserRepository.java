package com.example.Tutorly.repository.interfaces;


import com.example.Tutorly.domain.User;

public interface IUserRepository {
    User findByEmail(String email);
    void deleteAll();
    User findById(Long id);
}
