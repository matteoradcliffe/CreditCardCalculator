package com.carlcard.simulator.model;

/**
 * Enumeration of transaction types such as purchase, payment, fee, and interest.
 * 
 * Types allow the simulator to treat each transaction according to business rules.
 */


public enum TransactionType {
    PURCHASE,
    PAYMENT,
    FEE,
    INTEREST
}