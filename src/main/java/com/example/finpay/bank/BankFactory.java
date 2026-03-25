package com.example.finpay.bank;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class BankFactory {

    private final Map<String, BankClient> banks;

    public BankClient getBank(String bank) {

        return banks.get(bank);
    }
}
