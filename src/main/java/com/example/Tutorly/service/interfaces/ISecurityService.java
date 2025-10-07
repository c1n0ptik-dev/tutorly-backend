package com.example.Tutorly.service.interfaces;

public interface ISecurityService {
    String hashThePassword(String password);
    Boolean arePasswordsEqual(String inputedPassword, String hashedPassword);
}
