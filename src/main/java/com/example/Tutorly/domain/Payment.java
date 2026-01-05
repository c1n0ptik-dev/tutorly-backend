package com.example.Tutorly.domain;

import com.example.Tutorly.enums.PaymentStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Payment {
    private Long id;
    private Long userId;
    private Long classId;
    private String stripeSessionId;
    private Long amount;
    private PaymentStatus status;

    public void updateStatus(PaymentStatus status){
        this.status = status;
    }
}
