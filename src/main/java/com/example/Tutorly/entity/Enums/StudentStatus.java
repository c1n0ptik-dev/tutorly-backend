package com.example.Tutorly.entity.Enums;

public enum StudentStatus {
    ACTIVE, 
    BANNED;

    public String getStatus(){
        return "STATUS_" + name();
    }
}
