package com.example.Tutorly.service.core;

import org.springframework.stereotype.Service;
import com.example.Tutorly.domain.Payment;
import com.example.Tutorly.enums.PaymentStatus;
import com.example.Tutorly.repository.interfaces.IPaymentRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PaymentService {
    private final IPaymentRepository paymentRepository;

    public Payment save(Payment payment) {
        return paymentRepository.save(payment);
    }

    public Payment findById(Long id) {
        return paymentRepository.findById(id);
    }

    public Payment findBySessionId(String sessionId) {
        return paymentRepository.findBySessionId(sessionId);
    }

    public Payment updateStatus(String sessionId, PaymentStatus status) {
        Payment payment = paymentRepository.findBySessionId(sessionId);
        payment.updateStatus(status);
        return paymentRepository.save(payment);
    }
}
