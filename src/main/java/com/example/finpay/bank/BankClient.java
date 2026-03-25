package com.example.finpay.bank;

import com.example.finpay.entity.Payment;

public interface BankClient {

    boolean transfer(Payment payment);

}
