package com.example.finpay.notification.observer;

import com.example.finpay.notification.event.PaymentEvent;

public interface PaymentObserver {

    void update(PaymentEvent event);

}
