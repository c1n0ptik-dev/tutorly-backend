package com.example.Tutorly.repository.interfaces;


import java.util.Map;
import com.example.Tutorly.model.User;

public interface IUserRepository {
    User findByEmail(String email);
    void deleteAll();
    Map<String, Integer> getAdminDashboardData();
}
