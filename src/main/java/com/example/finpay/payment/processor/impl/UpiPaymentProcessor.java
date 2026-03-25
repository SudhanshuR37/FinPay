package com.example.finpay.payment.processor.impl;

import com.example.finpay.entity.Payment;
import com.example.finpay.payment.processor.AbstractPaymentProcessor;
import org.springframework.stereotype.Component;

@Component
public class UpiPaymentProcessor extends AbstractPaymentProcessor {

    @Override
    protected void executePayment(Payment payment) {

        // UPI specific logic
        System.out.println("Processing UPI payment");

    }
}