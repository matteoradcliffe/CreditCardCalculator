package com.carlcard.simulator.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Immutable value object representing a single account transaction.
 * 
 * A Transaction captures the posting date, amount, category, and type
 * (e.g., purchase, fee, payment). Transactions are loaded from CSV and
 * consumed by the account and simulator logic.
 */


public class Transaction {
	private final LocalDate date;
    private final double amount;
    private final String category;
    private final String type;

    public Transaction(LocalDate date, double amount, String category, String type) {
        this.date = Objects.requireNonNull(date, "date cannot be null");
        this.category = Objects.requireNonNull(category, "category cannot be null");
        this.type = Objects.requireNonNull(type, "type cannot be null");
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getType() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Transaction)) return false;
        Transaction that = (Transaction) o;
        return Double.compare(that.amount, amount) == 0 &&
                date.equals(that.date) &&
                category.equals(that.category) &&
                type.equals(that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, amount, category, type);
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "date=" + date +
                ", amount=" + amount +
                ", category='" + category + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
