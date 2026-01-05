package com.example.Tutorly.dto;

import com.stripe.param.checkout.SessionCreateParams;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CheckoutSessionRequestDTO {
    private SessionCreateParams sessionCreateParams;
    private long unitAmount;
}
