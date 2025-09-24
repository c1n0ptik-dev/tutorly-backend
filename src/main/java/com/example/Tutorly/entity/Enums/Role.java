package com.example.Tutorly.entity.Enums;

public enum Role {
    USER, 
    TUTOR,
    ADMIN;

    public String getRole(){
        return "ROLE_" + name();
    }
}
