package com.carlcard.simulator.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Immutable result object describing the outcome of a full account simulation.
 * 
 * AccountSimulationResult exposes statements and summary metrics such as
 * total interest, total fees, rewards earned, and final balance.
 */

public final class AccountSimulationResult {

    private final List<MonthlyStatement> statements;

    private final BigDecimal totalInterest;
    private final BigDecimal totalFees;
    private final BigDecimal totalRewards;
    private final BigDecimal finalBalance;

    public AccountSimulationResult(
            List<MonthlyStatement> statements,
            BigDecimal totalInterest,
            BigDecimal totalFees,
            BigDecimal totalRewards,
            BigDecimal finalBalance
    ) {
        this.statements = Collections.unmodifiableList(
                Objects.requireNonNull(statements, "statements cannot be null")
        );
        this.totalInterest = Objects.requireNonNull(totalInterest, "totalInterest cannot be null");
        this.totalFees = Objects.requireNonNull(totalFees, "totalFees cannot be null");
        this.totalRewards = Objects.requireNonNull(totalRewards, "totalRewards cannot be null");
        this.finalBalance = Objects.requireNonNull(finalBalance, "finalBalance cannot be null");
    }

    public List<MonthlyStatement> getStatements() {
        return statements;
    }

    public BigDecimal getTotalInterest() {
        return totalInterest;
    }

    public BigDecimal getTotalFees() {
        return totalFees;
    }

    public BigDecimal getTotalRewards() {
        return totalRewards;
    }

    public BigDecimal getFinalBalance() {
        return finalBalance;
    }
}
