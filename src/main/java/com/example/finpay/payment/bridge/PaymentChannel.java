package com.example.finpay.payment.bridge;

import com.example.finpay.entity.Payment;

public interface PaymentChannel {

    void process(Payment payment);

}
