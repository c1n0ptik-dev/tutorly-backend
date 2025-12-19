package com.example.Tutorly.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorly.dto.response.StripeResponse;
import com.example.Tutorly.service.interfaces.IPaymentsManagmentService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/payments")
public class PaymentController {
    private final IPaymentsManagmentService paymentsManagmentService;

    @PostMapping
    public ResponseEntity<StripeResponse> checkout(@RequestParam Long classId) {
        StripeResponse response = paymentsManagmentService.checkout(classId);
        return ResponseEntity.ok(response);
    }
}
