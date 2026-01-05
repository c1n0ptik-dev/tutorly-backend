package com.example.Tutorly.repository.SpringDataRepositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.Tutorly.repository.entity.PaymentEntity;

public interface SpringDataPaymentRepository extends JpaRepository<PaymentEntity, Long> {

    @Query(value = """
            SELECT p FROM PaymentEntity p WHERE p.stripeSessionId = :sessionId
            """)
    public PaymentEntity findBySessionId(@Param("sessionId") String sessionId);
}
