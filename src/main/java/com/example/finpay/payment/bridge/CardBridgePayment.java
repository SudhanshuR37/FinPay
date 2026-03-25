package com.example.finpay.payment.bridge;

import com.example.finpay.entity.Payment;

public class CardBridgePayment extends BridgePayment {

    public CardBridgePayment(PaymentChannel channel) {
        super(channel);
    }

    @Override
    public void makePayment(Payment payment) {

        System.out.println("Card payment");

        channel.process(payment);
    }
}
