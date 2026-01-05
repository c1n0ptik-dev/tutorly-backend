package com.example.Tutorly.service.interfaces;

import java.security.Principal;

import com.example.Tutorly.dto.response.StripeResponseDTO;

public interface PaymentService {

    void webhook(String payload, String sigHeader);

    StripeResponseDTO checkout(Long id, Principal principal);

}