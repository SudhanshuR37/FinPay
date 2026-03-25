package com.example.finpay.ledger.iterator;

import com.example.finpay.entity.Transaction;

public interface TransactionIterator {

    boolean hasNext();

    Transaction next();

}
