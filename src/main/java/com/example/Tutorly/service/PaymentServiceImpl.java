package com.example.Tutorly.service;

import java.security.Principal;

import org.springframework.stereotype.Service;
import com.example.Tutorly.dto.response.StripeResponseDTO;
import com.example.Tutorly.service.interfaces.PaymentService;
import com.example.Tutorly.service.payment.StripeService;
import com.example.Tutorly.service.payment.WebhookService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    
    private final StripeService stripeService;
    private final WebhookService webhookService;

    @Override
    public StripeResponseDTO checkout(Long id, Principal principal) {
        return stripeService.checkout(id, principal);
    }

    @Override
    public void webhook(String payload, String sigHeader) {
        webhookService.handleEvent(payload, sigHeader);
    }
}
