package com.example.Tutorly.service.core;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.example.Tutorly.exception.UserNotFoundException;
import com.example.Tutorly.repository.interfaces.IUserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final IUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) {
        UserDetails user = userRepository.findByEmail(username);
        if (user == null) {
            throw new UserNotFoundException("User not found with email " + username);
        }
        return user;
    }
}