package com.example.Tutorly.service;

import org.springframework.stereotype.Service;
import com.example.Tutorly.domain.User;
import com.example.Tutorly.dto.request.UpdateProfileDTO;
import com.example.Tutorly.dto.response.ProfileDTO;
import com.example.Tutorly.service.core.UserService;
import com.example.Tutorly.service.interfaces.ProfileService;
import com.example.Tutorly.service.mapper.UserMapper;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProfileServiceImpl implements ProfileService {
    private final UserService userService;
    private final UserMapper userMapper;

    @Override
    public ProfileDTO getUserProfileData(String email) {
        User user = userService.loadUserByUsername(email);
        return userMapper.tProfileDTO(user);
    }

    @Override
    public void updateProfileData(String email, UpdateProfileDTO updateProfileDTO) {
        userService.updateUser(email, updateProfileDTO);
    }
}
