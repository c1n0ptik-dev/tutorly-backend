package com.example.Tutorly.controller;

import java.security.Principal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.Tutorly.dto.response.StripeResponseDTO;
import com.example.Tutorly.service.interfaces.PaymentService;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService paymentsManagmentService;

    @PostMapping
    public ResponseEntity<StripeResponseDTO> checkout(@RequestParam Long classId, Principal principal) {
        StripeResponseDTO response = paymentsManagmentService.checkout(classId, principal);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/webhook")
    public ResponseEntity<Void> webhook(@RequestBody String payload,
            @RequestHeader("Stripe-Signature") String sigHeader) {

        // System.out.println(payload);
        System.out.println("Payload preview: " + payload.substring(0, Math.min(payload.length(), 100)));
        System.out.println("Sig header: " + sigHeader.length());
        
        paymentsManagmentService.webhook(payload, sigHeader);
        return ResponseEntity.ok().build();
    }
}
