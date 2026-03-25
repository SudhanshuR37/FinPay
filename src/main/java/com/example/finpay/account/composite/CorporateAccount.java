package com.example.finpay.account.composite;

import com.example.finpay.account.component.AccountComponent;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CorporateAccount implements AccountComponent {

    private final List<AccountComponent> accounts =
            new ArrayList<>();

    @Override
    public void add(AccountComponent account) {
        accounts.add(account);
    }

    @Override
    public void remove(AccountComponent account) {
        accounts.remove(account);
    }

    @Override
    public BigDecimal getBalance() {

        BigDecimal total = BigDecimal.ZERO;

        for (AccountComponent account : accounts) {
            total = total.add(account.getBalance());
        }

        return total;
    }
}
