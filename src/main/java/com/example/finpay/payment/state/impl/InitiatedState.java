package com.example.finpay.payment.state.impl;

import com.example.finpay.enums.PaymentStatus;
import com.example.finpay.payment.state.PaymentContext;

public class InitiatedState implements PaymentState {

    @Override
    public void process(PaymentContext context) {

        context.getPayment().setStatus(PaymentStatus.PROCESSING);

        context.setState(new ProcessingState());
    }
}
