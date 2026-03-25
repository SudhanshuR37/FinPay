package com.example.finpay.payment.state.impl;

import com.example.finpay.enums.PaymentStatus;
import com.example.finpay.payment.state.PaymentContext;

public class ProcessingState implements PaymentState {

    @Override
    public void process(PaymentContext context) {

        context.getPayment().setStatus(PaymentStatus.SUCCESS);

        context.setState(new SuccessState());
    }
}
