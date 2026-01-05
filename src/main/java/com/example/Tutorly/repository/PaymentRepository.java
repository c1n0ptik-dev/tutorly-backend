package com.example.Tutorly.repository;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.domain.Payment;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataPaymentRepository;
import com.example.Tutorly.repository.entity.PaymentEntity;
import com.example.Tutorly.repository.entityMapper.PaymentEntityMapper;
import com.example.Tutorly.repository.interfaces.IPaymentRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class PaymentRepository implements IPaymentRepository {

    private final SpringDataPaymentRepository springDataPaymentRepository;
    private final PaymentEntityMapper paymentEntityMapper;

    @Override
    public Payment save(Payment payment) {
        PaymentEntity paymentEnity = paymentEntityMapper.toEntity(payment);
        PaymentEntity savedEntity = springDataPaymentRepository.save(paymentEnity);
        return paymentEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Payment findById(Long id) {
        PaymentEntity paymentEntity = springDataPaymentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Entity not found"));
        return paymentEntityMapper.toDomain(paymentEntity);
    }

    @Override
    public Payment findBySessionId(String sessionId) {
        PaymentEntity paymentEntity = springDataPaymentRepository.findBySessionId(sessionId);
        return paymentEntityMapper.toDomain(paymentEntity);
    }
}
