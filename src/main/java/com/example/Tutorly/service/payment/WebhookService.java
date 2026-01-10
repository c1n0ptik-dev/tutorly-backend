package com.example.Tutorly.service.payment;

import com.example.Tutorly.domain.Class;
import com.example.Tutorly.domain.Payment;
import com.example.Tutorly.domain.Student;
import com.example.Tutorly.dto.ClassDTO;
import org.springframework.stereotype.Service;
import com.example.Tutorly.configuration.StripeConfig;
import com.example.Tutorly.enums.ClassStatus;
import com.example.Tutorly.enums.PaymentStatus;
import com.example.Tutorly.exception.EventCreationException;
import com.example.Tutorly.exception.PaymentFailedException;
import com.example.Tutorly.service.classes.RemoveOverlapping;
import com.example.Tutorly.service.core.ClassService;
import com.example.Tutorly.service.core.PaymentService;
import com.example.Tutorly.service.core.StudentService;
import com.example.Tutorly.service.mapper.ClassMapper;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class WebhookService {

    private final StripeConfig stripeConfig;
    private final PaymentService paymentService;
    private final StudentService studentService;
    private final ClassService classService;
    private final ClassMapper classMapper;
    private final RemoveOverlapping removeOverlapping;

    private static final PaymentStatus SUCCESS = PaymentStatus.SUCCEDED;
    private static final PaymentStatus FAILED = PaymentStatus.FAILED;

    private static final String PAYMENT_SUCCEEDED = "payment_intent.succeeded";
    private static final String PAYMENT_CANCELLED = "payment_intent.cancelled";

    private Event constructEvent(String payload, String sigHeader) {
        String key = stripeConfig.getKey();
        if (key == null || sigHeader == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        try {
            return Webhook.constructEvent(payload, sigHeader, key);
        } catch (SignatureVerificationException exception) {
            throw new EventCreationException(exception.getMessage());
        }
    }

    @Transactional
    private void succeededPayment(Long classId, String sessionId, Long userId) {
        Payment payment = paymentService.findBySessionId(sessionId);

        if (payment.getStatus() == PaymentStatus.SUCCEDED) {
            return;
        }

        paymentService.updateStatus(sessionId, SUCCESS);

        Student student = studentService.findById(userId);
        Class loadedClass = classService.getById(classId);

        if (!payment.getStatus().equals(PaymentStatus.SUCCEDED))
            throw new IllegalArgumentException("An error occured while processing the payment.");

        loadedClass.setStudent(student);
        loadedClass.setStatus(ClassStatus.BOOKED);

        ClassDTO classDTO = classMapper.toDTO(loadedClass);
        removeOverlapping.remove(classDTO);
    }

    private void failedPayment(String sessionId) {
        paymentService.updateStatus(sessionId, FAILED);
        throw new PaymentFailedException("Payment failed.");
    }

    public void handleEvent(String payload, String sigHeader) {
        Event event = constructEvent(payload, sigHeader);
        Session session = (Session) event.getDataObjectDeserializer().getObject()
                .orElseThrow(() -> new RuntimeException("Error retrieving the session"));

        String stringClassId = session.getMetadata().get("classId");
        Long classId = Long.parseLong(stringClassId);

        String stringUserId = session.getMetadata().get("userId");
        Long userId = Long.parseLong(stringUserId);

        String sessionId = session.getId();
        ;

        if (event.getType().equals(PAYMENT_SUCCEEDED)) {
            succeededPayment(classId, sessionId, userId);
        } else if (event.getType().equals(PAYMENT_CANCELLED)) {
            failedPayment(sessionId);
        } else {
            throw new IllegalArgumentException("Argument not valid.");
        }
    }
}