package com.example.Tutorly.service.core;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.User;
import com.example.Tutorly.dto.request.UpdateProfileDTO;
import com.example.Tutorly.exception.UserAlreadyExistsException;
import com.example.Tutorly.exception.UserNotFoundException;
import com.example.Tutorly.repository.interfaces.IUserRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@AllArgsConstructor
public class UserService {
    private final IUserRepository userRepository;

    public void verifyUserNotExists(String email) {
        UserDetails user = userRepository.findByEmail(email);

        if (user != null) {

            log.error("User already exists.");
            throw new UserAlreadyExistsException(user.getUsername());
        }
    }

    public User loadUserByUsername(String username) {
        User user = userRepository.findByEmail(username);
        if (user == null) {
            throw new UserNotFoundException("User not found with email: " + username);
        }
        return user;
    }

    public User updateUser(String email, UpdateProfileDTO updateProfileDTO) {
        return userRepository.updateUser(email, updateProfileDTO);
    }

    public String getRole(String email){
        return userRepository.getRole(email);
    }

    // public User updateEmail(String newEmail, String currentEmail) {
    //     return userRepository.updateEmail(newEmail, currentEmail);
    // }
}
