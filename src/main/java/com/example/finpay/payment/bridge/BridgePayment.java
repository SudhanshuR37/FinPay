package com.example.finpay.payment.bridge;

import com.example.finpay.entity.Payment;

public abstract class BridgePayment {

    protected PaymentChannel channel;

    public BridgePayment(PaymentChannel channel) {
        this.channel = channel;
    }

    public abstract void makePayment(Payment payment);
}
