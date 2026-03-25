package com.example.finpay.bank.adapter;

import com.example.finpay.bank.BankClient;
import com.example.finpay.bank.external.HdfcBankApi;
import com.example.finpay.entity.Payment;
import org.springframework.stereotype.Component;

@Component
public class HdfcBankAdapter implements BankClient {

    private final HdfcBankApi api = new HdfcBankApi();

    @Override
    public boolean transfer(Payment payment) {

        return api.sendMoney(
                payment.getFromAccount(),
                payment.getToAccount(),
                payment.getAmount().doubleValue()
        );
    }
}
