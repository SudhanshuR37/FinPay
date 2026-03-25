package com.example.finpay.payment.state;

import com.example.finpay.entity.Payment;
import com.example.finpay.payment.state.impl.PaymentState;

public class PaymentContext {

    private PaymentState state;

    private Payment payment;

    public PaymentContext(PaymentState state, Payment payment) {
        this.state = state;
        this.payment = payment;
    }

    public void setState(PaymentState state) {
        this.state = state;
    }

    public Payment getPayment() {
        return payment;
    }

    public void process() {
        state.process(this);
    }
}