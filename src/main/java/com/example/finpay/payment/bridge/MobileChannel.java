package com.example.finpay.payment.bridge;

import com.example.finpay.entity.Payment;

public class MobileChannel implements PaymentChannel {

    @Override
    public void process(Payment payment) {

        System.out.println("Processing via mobile channel");

    }
}
