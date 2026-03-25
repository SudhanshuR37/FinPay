package com.example.finpay.payment.bridge;

import com.example.finpay.entity.Payment;

public class UpiBridgePayment extends BridgePayment {

    public UpiBridgePayment(PaymentChannel channel) {
        super(channel);
    }

    @Override
    public void makePayment(Payment payment) {

        System.out.println("UPI payment");

        channel.process(payment);
    }
}
