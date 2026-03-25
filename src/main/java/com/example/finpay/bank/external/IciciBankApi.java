package com.example.finpay.bank.external;

public class IciciBankApi {

    public boolean makeTransfer(String src, String dest, double amount) {

        System.out.println("ICICI transfer executed");

        return true;
    }
}
