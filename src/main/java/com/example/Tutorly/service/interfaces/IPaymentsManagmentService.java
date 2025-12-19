package com.example.Tutorly.service.interfaces;

import com.example.Tutorly.dto.response.StripeResponse;

public interface IPaymentsManagmentService {

    StripeResponse checkout(Long id);

}