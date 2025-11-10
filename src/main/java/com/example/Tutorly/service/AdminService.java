package com.example.Tutorly.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.TutorStatusCountDTO;
import com.example.Tutorly.repository.UserRepository;
import com.example.Tutorly.service.interfaces.IAdminService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdminService implements IAdminService {
    private final UserRepository userRepository;

    @Override
    public TutorStatusCountDTO getAdminDashboardData() {
        Map<String, Integer> data = userRepository.getAdminDashboardData();
        return TutorStatusCountDTO.builder().totalTutors(data.get("totalTutors"))
                .pendingTutors(data.get("pendingTutors")).verifiedTutors(data.get("verified")).build();
    }
}
