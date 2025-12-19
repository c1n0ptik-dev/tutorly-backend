package com.example.Tutorly.service;

import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.response.StripeResponse;
import com.example.Tutorly.service.core.StripeService;
import com.example.Tutorly.service.interfaces.IPaymentsManagmentService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PaymentsManagmentService implements IPaymentsManagmentService {
    private final StripeService stripeService;

    @Override
    public StripeResponse checkout(Long id) {
        return stripeService.checkout(id);
    }
}
