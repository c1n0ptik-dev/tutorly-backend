package com.example.Tutorly.entity.Enums;

public enum TeacherStatus {
  PENDIGN,
  VERIFIED,
  BANNED;

  public String getStatus() {
    return "STATUS_" + name();
  }
}
