package com.example.finpay.payment.state.impl;

import com.example.finpay.payment.state.PaymentContext;

public class SuccessState implements PaymentState {

    @Override
    public void process(PaymentContext context) {

        // final state

        System.out.println("Payment successful");
    }
}