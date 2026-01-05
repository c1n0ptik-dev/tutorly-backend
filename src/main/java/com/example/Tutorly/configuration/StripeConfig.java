package com.example.Tutorly.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;
import com.stripe.Stripe;

import jakarta.annotation.PostConstruct;

@Configuration
public class StripeConfig {

    @Value("${stripe.secret.key}")
    private String key;

    @PostConstruct
    public void initStripe() {
        Stripe.apiKey = this.key;
    }

    public String getKey(){
        return key;
    }
}
