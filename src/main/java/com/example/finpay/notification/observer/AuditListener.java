package com.example.finpay.notification.observer;

import com.example.finpay.notification.event.PaymentEvent;
import org.springframework.stereotype.Component;

@Component
public class AuditListener implements PaymentObserver {

    @Override
    public void update(PaymentEvent event) {

        System.out.println("Audit log saved for payment: "
                + event.getPayment().getId());

    }
}