package com.example.finpay.payment.mediator;

import com.example.finpay.entity.Payment;

public interface PaymentMediator {

    void process(Payment payment);

}