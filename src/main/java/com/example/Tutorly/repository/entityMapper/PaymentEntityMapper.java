package com.example.Tutorly.repository.entityMapper;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Payment;
import com.example.Tutorly.domain.User;
import com.example.Tutorly.repository.ClassRepository;
import com.example.Tutorly.repository.UserRepository;
import com.example.Tutorly.repository.entity.PaymentEntity;
import com.example.Tutorly.domain.Class;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PaymentEntityMapper {
    private final UserEntityMapper userEntityMapper;
    private final UserRepository userRepository;
    private final ClassRepository classRepository;
    private final ClassEntityMapper classEntityMapper;

    public PaymentEntity toEntity(Payment domain) {
        if (domain == null) {
            return null;
        }

        User user = userRepository.findById(domain.getUserId());
        Class domainClass = classRepository.findById(domain.getClassId());

        return PaymentEntity.builder().id(domain.getId()).user(userEntityMapper.userToUserEntity(user))
                .processedClass(classEntityMapper.toEntity(domainClass))
                .amount(domain.getAmount()).status(domain.getStatus()).stripeSessionId(domain.getStripeSessionId())
                .build();
    }

    public Payment toDomain(PaymentEntity entity) {
        if (entity == null) {
            return null;
        }

        return Payment.builder().id(entity.getId()).userId(entity.getUser().getId())
                .classId(entity.getProcessedClass().getId())
                .amount(entity.getAmount()).status(entity.getStatus()).stripeSessionId(entity.getStripeSessionId())
                .build();
    }
}
