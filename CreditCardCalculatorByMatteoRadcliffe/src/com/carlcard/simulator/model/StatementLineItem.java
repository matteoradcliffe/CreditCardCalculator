package com.carlcard.simulator.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a single line item on a monthly statement.
 * 
 * Line items correspond to underlying transactions or adjustments and are
 * used to render statements for the user.
 */

public final class StatementLineItem {

    private final LocalDate date;
    private final String description;
    private final BigDecimal amount;
    private final TransactionType type;

    public StatementLineItem(LocalDate date, String description, BigDecimal amount, TransactionType type) {
        this.date = Objects.requireNonNull(date, "date cannot be null");
        this.description = Objects.requireNonNull(description, "description cannot be null");
        this.amount = Objects.requireNonNull(amount, "amount cannot be null");
        this.type = Objects.requireNonNull(type, "type cannot be null");
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }
}