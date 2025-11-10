package com.example.Tutorly.enums;

public enum TeacherStatus {
  PENDING,
  VERIFIED,
  BANNED;

  public String getStatus() {
    return "STATUS_" + name();
  }
}
