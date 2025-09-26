package com.example.Tutorly.entity.Enums;

public enum AdminLevel {
    SUPERADMIN,
    MODERATOR,
    SUPPORT_STAFF;

    public String getRole(){
        return "ROLE_" + name();
    }

}
