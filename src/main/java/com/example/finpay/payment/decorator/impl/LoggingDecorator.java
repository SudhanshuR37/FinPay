package com.example.finpay.payment.decorator.impl;

import com.example.finpay.entity.Payment;
import com.example.finpay.payment.processor.PaymentProcessor;
import com.example.finpay.payment.decorator.PaymentProcessorDecorator;

public class LoggingDecorator extends PaymentProcessorDecorator {

    public LoggingDecorator(PaymentProcessor processor) {
        super(processor);
    }

    @Override
    public Payment process(Payment payment) {

        System.out.println("Starting payment: " + payment.getId());

        Payment result = super.process(payment);

        System.out.println("Payment completed: " + payment.getId());

        return result;
    }
}
