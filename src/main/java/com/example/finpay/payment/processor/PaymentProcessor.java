package com.example.finpay.payment.processor;

import com.example.finpay.entity.Payment;

public interface PaymentProcessor {

    Payment process(Payment payment);
}
