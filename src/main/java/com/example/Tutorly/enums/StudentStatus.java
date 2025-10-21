package com.example.Tutorly.enums;

public enum StudentStatus {
    ACTIVE, 
    BANNED;

    public String getStatus(){
        return "STATUS_" + name();
    }
}
