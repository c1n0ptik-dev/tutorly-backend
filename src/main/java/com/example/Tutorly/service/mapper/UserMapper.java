package com.example.Tutorly.service.mapper;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.User;
import com.example.Tutorly.dto.response.ProfileDTO;

@Service
public class UserMapper {
    public ProfileDTO tProfileDTO(User domain) {
        if (domain == null) {
            return null;
        }

        return ProfileDTO.builder().fullName(domain.getFullName()).email(domain.getEmail())
                .phoneNumber(domain.getPhoneNumber()).timeZone(domain.getTimeZone()).build();
    }
}
