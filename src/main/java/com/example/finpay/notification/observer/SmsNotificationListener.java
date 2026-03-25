package com.example.finpay.notification.observer;

import com.example.finpay.notification.event.PaymentEvent;
import org.springframework.stereotype.Component;

@Component
public class SmsNotificationListener implements PaymentObserver {

    @Override
    public void update(PaymentEvent event) {

        System.out.println("SMS sent for payment: "
                + event.getPayment().getId());

    }
}
