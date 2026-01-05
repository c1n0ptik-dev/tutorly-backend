package com.example.Tutorly.repository.interfaces;

import com.example.Tutorly.domain.Payment;

public interface IPaymentRepository {

    Payment save(Payment payment);

    Payment findById(Long id);

    Payment findBySessionId(String sessionId);

}