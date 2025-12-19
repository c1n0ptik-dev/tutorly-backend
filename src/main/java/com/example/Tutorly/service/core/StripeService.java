package com.example.Tutorly.service.core;

import org.springframework.stereotype.Service;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.dto.response.StripeResponse;
import com.example.Tutorly.repository.interfaces.IClassRepository;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

@Service
public class StripeService {
    
    @Autowired
    private IClassRepository classRepository;

    @Value("${stripe.secret.key}")
    private String key;

    private SessionCreateParams setUpParams(Class domainClass) {
        Stripe.apiKey = key;
        Double commission = domainClass.getPrice() * 0.1 * 100;

        SessionCreateParams.LineItem.PriceData.ProductData classData = SessionCreateParams.LineItem.PriceData.ProductData
                .builder().setName(domainClass.getLessonType()).build();

        SessionCreateParams.LineItem.PriceData priceData = SessionCreateParams.LineItem.PriceData.builder()
                .setCurrency("EUR").setUnitAmount(
                        (long) Math.floor(domainClass.getPrice() * 100 + commission))
                .setProductData(classData)
                .build();

        SessionCreateParams.LineItem lineItem = SessionCreateParams.LineItem.builder().setQuantity(1L)
                .setPriceData(priceData).build();

        SessionCreateParams params = SessionCreateParams.builder().setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:5173/payment/success?classId=" + domainClass.getId())
                .setCancelUrl("http://localhost:8080/1234768").addLineItem(lineItem).build();

        return params;
    }

    public StripeResponse checkout(Long id) {
        Class domainClass = classRepository.getById(id);

        SessionCreateParams params = setUpParams(domainClass);
        Session session = null;

        try {
            session = Session.create(params);
        } catch (StripeException exception) {
            throw new IllegalArgumentException(exception);
        }

        return StripeResponse.builder().sessionId(session.getId()).url(session.getUrl()).build();
    }
}
