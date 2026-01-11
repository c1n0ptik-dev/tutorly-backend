package com.example.Tutorly.service.payment;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.domain.Payment;
import com.example.Tutorly.domain.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.example.Tutorly.enums.ClassStatus;
import com.example.Tutorly.enums.PaymentStatus;
import com.example.Tutorly.service.classes.RemoveOverlapping;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.core.PaymentService;
import com.example.Tutorly.service.core.StudentService;
import com.google.gson.JsonSyntaxException;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.model.EventDataObjectDeserializer;
import com.stripe.model.StripeObject;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class WebhookService {

    private final PaymentService paymentService;
    private final StudentService studentService;
    private final ClassService classService;
    private final RemoveOverlapping removeOverlapping;

    private static final PaymentStatus SUCCESS = PaymentStatus.SUCCEDED;
    private static final String PAYMENT_SUCCEEDED = "checkout.session.completed";

    @Value("${stripe.secret.webhook.key}")
    private String paymentSecret;

    private Event constructStripeEvent(String payload, String sigHeader) {
        if (sigHeader == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        try {
            System.out.println("Returning");
            return Webhook.constructEvent(payload, sigHeader, paymentSecret);

        } catch (JsonSyntaxException e) {
            throw new IllegalArgumentException("Arguments cannot be null");
        } catch (SignatureVerificationException e) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
    }

    @Transactional
    private void succeededPayment(Long classId, String sessionId, Long userId) {
        Payment payment = paymentService.findBySessionId(sessionId);

        if (payment.getStatus() == PaymentStatus.SUCCEDED) {
            return;
        }

        Payment updatedPayment = paymentService.updateStatus(sessionId, SUCCESS);

        Student student = studentService.findById(userId);
        Class loadedClass = classService.getById(classId);

        if (!updatedPayment.getStatus().equals(PaymentStatus.SUCCEDED)){
            throw new IllegalArgumentException("An error occured while processing the payment.");
        }

        loadedClass.setStudent(student);
        loadedClass.setStatus(ClassStatus.BOOKED);

        Class updatedClass = classService.save(loadedClass);
        removeOverlapping.remove(updatedClass);
    }

    public void handleEvent(String payload, String sigHeader) {
        Event event = constructStripeEvent(payload, sigHeader);

        StripeObject stripeObject = null;
        EventDataObjectDeserializer dataObjectDeserializer = event.getDataObjectDeserializer();

        if (dataObjectDeserializer.getObject().isPresent()){
            stripeObject = dataObjectDeserializer.getObject().get();
        }
        else {
            throw new IllegalArgumentException();
        }

        System.out.println(4);

        if (event.getType().equals(PAYMENT_SUCCEEDED)) {
            Session session = (Session) stripeObject;
            String stringClassId = session.getMetadata().get("classId");
            Long classId = Long.parseLong(stringClassId);
            String stringUserId = session.getMetadata().get("userId");
            Long userId = Long.parseLong(stringUserId);

            String sessionId = session.getId();
            succeededPayment(classId, sessionId, userId);
        }
    }
}