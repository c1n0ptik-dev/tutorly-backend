package com.example.Tutorly.service.interfaces;

import com.example.Tutorly.dto.request.UpdateProfileDTO;
import com.example.Tutorly.dto.response.ProfileDTO;

public interface ProfileService {

    ProfileDTO getUserProfileData(String email);

    void updateProfileData(String email, UpdateProfileDTO updateProfileDTO);

}