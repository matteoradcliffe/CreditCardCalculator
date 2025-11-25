package com.carlcard.simulator.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import com.carlcard.simulator.strategies.interest.InterestCalculationStrategy;
import com.carlcard.simulator.strategies.payment.PaymentStrategy;

/**
 * Domain model for a single credit card account.
 * 
 * A CreditCardAccount tracks transactions, statements, balances, interest,
 * fees, and rewards over time. It exposes operations used by the simulator
 * to apply interest, payments, and rewards under different strategies.
 */

public final class CreditCardAccount {

    private final List<Transaction> transactions;
    private final List<MonthlyStatement> statements;

    private final BigDecimal apr;
    private final BigDecimal penaltyApr;

    public CreditCardAccount(BigDecimal apr, BigDecimal penaltyApr) {
        this.apr = Objects.requireNonNull(apr, "apr cannot be null");
        this.penaltyApr = Objects.requireNonNull(penaltyApr, "penaltyApr cannot be null");
        this.transactions = new ArrayList<>();
        this.statements = new ArrayList<>();
    }

    public void addTransaction(Transaction t) {
        Objects.requireNonNull(t, "transaction cannot be null");
        transactions.add(t);
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public BigDecimal computeMinimumPayment(MonthlyStatement stmt) {
        // Placeholder — final logic implemented in Wave 2/3
        Objects.requireNonNull(stmt, "statement cannot be null");
        return BigDecimal.ZERO;
    }

    public void applyInterest(MonthlyStatement stmt, InterestCalculationStrategy strategy) {
        // Placeholder — strategy will compute interest later
        Objects.requireNonNull(stmt, "statement cannot be null");
        Objects.requireNonNull(strategy, "strategy cannot be null");
    }

    public void applyRewards(MonthlyStatement stmt, PaymentStrategy paymentStrategy) {
        // Placeholder — payment strategy will update rewards later
        Objects.requireNonNull(stmt, "statement cannot be null");
        Objects.requireNonNull(paymentStrategy, "paymentStrategy cannot be null");
    }
}