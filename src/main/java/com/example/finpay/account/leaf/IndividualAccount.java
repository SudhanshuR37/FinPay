package com.example.finpay.account.leaf;

import com.example.finpay.account.component.AccountComponent;

import java.math.BigDecimal;

public class IndividualAccount implements AccountComponent {

    private BigDecimal balance;

    public IndividualAccount(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public void add(AccountComponent account) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void remove(AccountComponent account) {
        throw new UnsupportedOperationException();
    }

    @Override
    public BigDecimal getBalance() {
        return balance;
    }
}