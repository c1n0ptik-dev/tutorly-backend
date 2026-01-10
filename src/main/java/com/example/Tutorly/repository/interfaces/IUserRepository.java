package com.example.Tutorly.repository.interfaces;


import com.example.Tutorly.domain.User;
import com.example.Tutorly.dto.request.UpdateProfileDTO;

public interface IUserRepository {
    User findByEmail(String email);
    void deleteAll();
    User findById(Long id);
    User save(User user);
    String getRole(String email);
    User updateUser(String email, UpdateProfileDTO updateProfileDTO);
    // User updateEmail(String newEmail, String currentEmail);
}
