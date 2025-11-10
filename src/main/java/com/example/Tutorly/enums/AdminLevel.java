package com.example.Tutorly.enums;

public enum AdminLevel {
    SUPERADMIN,
    MODERATOR,
    SUPPORT_STAFF;

    public String getRole(){
        return "ROLE_" + name();
    }

}
