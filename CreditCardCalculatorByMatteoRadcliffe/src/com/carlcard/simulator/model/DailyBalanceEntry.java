package com.carlcard.simulator.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Immutable value object capturing the account balance on a specific day.
 * 
 * DailyBalanceEntry instances are used by interest strategies to compute
 * average daily balances and daily compounding.
 */

public final class DailyBalanceEntry {

    private final LocalDate date;
    private final BigDecimal balance;

    public DailyBalanceEntry(LocalDate date, BigDecimal balance) {
        this.date = Objects.requireNonNull(date, "date cannot be null");
        this.balance = Objects.requireNonNull(balance, "balance cannot be null");
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}

