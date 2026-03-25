package com.example.finpay.payment.state.impl;

import com.example.finpay.payment.state.PaymentContext;

public interface PaymentState {

    void process(PaymentContext context);

}
