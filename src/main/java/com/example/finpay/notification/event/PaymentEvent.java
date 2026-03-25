package com.example.finpay.notification.event;

import com.example.finpay.entity.Payment;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PaymentEvent {

    private Payment payment;

}
