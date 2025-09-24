package com.example.Tutorly.entity.Enums;

public enum Status {
    PENDIGN,
    VERIFIED,
    BANNED;

    public String getStatus(){
        return "STATUS_" + name();
    }
}
