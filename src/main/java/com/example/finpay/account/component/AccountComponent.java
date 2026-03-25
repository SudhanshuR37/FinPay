package com.example.finpay.account.component;

import java.math.BigDecimal;

public interface AccountComponent {

    void add(AccountComponent account);

    void remove(AccountComponent account);

    BigDecimal getBalance();

}
