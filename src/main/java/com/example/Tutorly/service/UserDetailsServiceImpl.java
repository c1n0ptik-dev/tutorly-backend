package com.example.Tutorly.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.Tutorly.repository.interfaces.IUserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserDetailsServiceImpl {

    private final IUserRepository userRepository;

    public UserDetailsService userDetailsService() {
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String username) {
                UserDetails user = userRepository.findByEmail(username);
                if (user == null){
                    throw new UsernameNotFoundException(username + "not found");
                }
                return user;
            }
        };
    }
}
