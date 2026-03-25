package com.example.finpay.bank.adapter;

import com.example.finpay.bank.BankClient;
import com.example.finpay.bank.external.IciciBankApi;
import com.example.finpay.entity.Payment;
import org.springframework.stereotype.Component;

@Component
public class IciciBankAdapter implements BankClient {

    private final IciciBankApi api = new IciciBankApi();

    @Override
    public boolean transfer(Payment payment) {

        return api.makeTransfer(
                payment.getFromAccount(),
                payment.getToAccount(),
                payment.getAmount().doubleValue()
        );
    }
}
