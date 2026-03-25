package com.example.finpay.account.service;

import com.example.finpay.account.component.AccountComponent;
import com.example.finpay.account.composite.CorporateAccount;
import com.example.finpay.account.leaf.IndividualAccount;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService {

    public BigDecimal getCorporateBalance() {

        AccountComponent wallet1 =
                new IndividualAccount(new BigDecimal("1000"));

        AccountComponent wallet2 =
                new IndividualAccount(new BigDecimal("2000"));

        CorporateAccount corporate =
                new CorporateAccount();

        corporate.add(wallet1);
        corporate.add(wallet2);

        return corporate.getBalance();
    }
}