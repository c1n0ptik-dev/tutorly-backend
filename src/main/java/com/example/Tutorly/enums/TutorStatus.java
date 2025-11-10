package com.example.Tutorly.enums;

public enum TutorStatus {
  PENDING,
  VERIFIED,
  BANNED;

  public String getStatus() {
    return "STATUS_" + name();
  }
}
