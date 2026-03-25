package com.example.finpay.bank.external;

public class HdfcBankApi {

    public boolean sendMoney(String from, String to, double amount) {

        System.out.println("HDFC transfer executed");

        return true;
    }
}