package com.carlcard.simulator.util;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import com.carlcard.simulator.model.Transaction;

/**
 * Iterator implementation for traversing Transaction collections.
 * 
 * TransactionIterator provides a uniform way to iterate through
 * transactions, supporting the Iterator pattern used by the simulator.
 */

public final class TransactionIterator implements Iterator<Transaction> {

    private final List<Transaction> transactions;
    private int index = 0;

    public TransactionIterator(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public boolean hasNext() {
        return index < transactions.size();
    }

    @Override
    public Transaction next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more transactions available");
        }
        return transactions.get(index++);
    }
}