package com.example.finpay.notification;

import com.example.finpay.notification.event.PaymentEvent;
import com.example.finpay.notification.observer.PaymentObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PaymentEventPublisher {

    private final List<PaymentObserver> observers;

    public void publish(PaymentEvent event) {

        for (PaymentObserver observer : observers) {
            observer.update(event);
        }
    }
}
