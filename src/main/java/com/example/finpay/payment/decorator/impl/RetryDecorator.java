package com.example.finpay.payment.decorator.impl;

import com.example.finpay.entity.Payment;
import com.example.finpay.payment.processor.PaymentProcessor;
import com.example.finpay.payment.decorator.PaymentProcessorDecorator;

public class RetryDecorator extends PaymentProcessorDecorator {

    public RetryDecorator(PaymentProcessor processor) {
        super(processor);
    }

    @Override
    public Payment process(Payment payment) {

        int attempts = 3;

        while (attempts-- > 0) {

            try {
                return super.process(payment);
            } catch (Exception e) {

                if (attempts == 0) {
                    throw e;
                }

                System.out.println("Retrying payment...");
            }
        }

        return payment;
    }
}
