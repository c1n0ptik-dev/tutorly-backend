package com.example.Tutorly.enums;

public enum TeacherStatus {
  PENDIGN,
  VERIFIED,
  BANNED;

  public String getStatus() {
    return "STATUS_" + name();
  }
}
