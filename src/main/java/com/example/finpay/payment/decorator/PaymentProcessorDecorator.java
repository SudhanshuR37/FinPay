package com.example.finpay.payment.decorator;

import com.example.finpay.entity.Payment;
import com.example.finpay.payment.processor.PaymentProcessor;

public abstract class PaymentProcessorDecorator implements PaymentProcessor {

    protected PaymentProcessor processor;

    public PaymentProcessorDecorator(PaymentProcessor processor) {
        this.processor = processor;
    }

    @Override
    public Payment process(Payment payment) {
        return processor.process(payment);
    }
}
