package com.example.Tutorly.service.payment;

import org.springframework.stereotype.Service;
import com.example.Tutorly.domain.Class;
import com.example.Tutorly.domain.Payment;
import com.example.Tutorly.domain.User;
import com.example.Tutorly.dto.CheckoutSessionRequestDTO;
import com.example.Tutorly.dto.response.StripeResponseDTO;
import com.example.Tutorly.enums.ClassStatus;
import com.example.Tutorly.enums.PaymentStatus;
import com.example.Tutorly.exception.ClassBookingException;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.core.PaymentService;
import com.example.Tutorly.service.core.UserService;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

import lombok.RequiredArgsConstructor;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Value;

@Service
@RequiredArgsConstructor
public class StripeService {
    private static final double COMMISSION_PERCENTAGE = 0.1;
    private static final String CURRENCY = "EUR";

    @Value("${stripe.success.url}")
    private String successUrl;

    @Value("${stripe.cancel.url}")
    private String cancelUrl;

    private final ClassService classService;
    private final PaymentService paymentService;
    private final UserService userService;

    private CheckoutSessionRequestDTO setUpParams(Class domainClass, Long userId) {
        long unitAmount = Math.round(domainClass.getPrice() * 100 * (1 + COMMISSION_PERCENTAGE));
        String successLink = successUrl + domainClass.getId();

        SessionCreateParams.LineItem.PriceData.ProductData productData = SessionCreateParams.LineItem.PriceData.ProductData
                .builder().setName(domainClass.getLessonType() + " class").build();

        SessionCreateParams.LineItem.PriceData priceData = SessionCreateParams.LineItem.PriceData.builder()
                .setCurrency(CURRENCY).setUnitAmount(unitAmount)
                .setProductData(productData)
                .build();

        SessionCreateParams.LineItem lineItem = SessionCreateParams.LineItem.builder().setQuantity(1L)
                .setPriceData(priceData).build();

        SessionCreateParams parameters = SessionCreateParams.builder().setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl(
                        successLink)
                .putMetadata("classId", domainClass.getId().toString())
                .putMetadata("userId", userId.toString())
                .setCancelUrl(cancelUrl).addLineItem(lineItem).build();

        return CheckoutSessionRequestDTO.builder().sessionCreateParams(parameters).unitAmount(unitAmount).build();
    }

    private Long savePayment(Class domainClass, long unitAmount, String sessionId, Principal principal) {
        User user = userService.loadUserByUsername(principal.getName());

        Payment payment = Payment.builder().classId(domainClass.getId()).userId(user.getId())
                .amount(unitAmount).status(PaymentStatus.PENDING).stripeSessionId(sessionId).build();
        return paymentService.save(payment).getId();
    }

    public StripeResponseDTO checkout(Long classId, Principal principal) {
        Class loadedClass = classService.getById(classId);
        User user = userService.loadUserByUsername(principal.getName());

        CheckoutSessionRequestDTO checkoutData = setUpParams(loadedClass, user.getId());
        Session session = null;

        if (!(loadedClass.getStatus() == ClassStatus.AVAILIABLE) || loadedClass.getStatus() == null)
            throw new ClassBookingException("Class cannot be booked.");

        try {
            session = Session.create(checkoutData.getSessionCreateParams());
            savePayment(loadedClass, checkoutData.getUnitAmount(), session.getId(), principal);

        } catch (StripeException exception) {
            throw new IllegalArgumentException("Stripe checkout failed", exception);
        }

        return StripeResponseDTO.builder().sessionId(session.getId()).url(session.getUrl()).build();
    }
}
