package com.example.Tutorly.repository.interfaces;

import com.example.Tutorly.model.User;

public interface IUserRepository {
    User findByEmail(String email);

    void deleteAll();
}
