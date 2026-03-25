package com.example.finpay.payment.memento;

import com.example.finpay.entity.Payment;

public class PaymentCaretaker {

    private PaymentMemento memento;

    public void save(Payment payment) {

        this.memento = new PaymentMemento(payment);
    }

    public Payment restore() {

        return memento.getPayment();
    }
}