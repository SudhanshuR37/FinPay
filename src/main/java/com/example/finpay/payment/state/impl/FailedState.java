package com.example.finpay.payment.state.impl;

public class FailedState implements PaymentState {

    @Override
    public void process(PaymentContext context) {

        System.out.println("Payment failed");
    }
}
