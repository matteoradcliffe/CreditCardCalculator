package com.carlcard.simulator.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Domain object representing a monthly credit card statement.
 * 
 * A MonthlyStatement aggregates the line items, daily balances, interest,
 * fees, rewards, and required payments for a single billing cycle.
 */

public final class MonthlyStatement {

    private final LocalDate startDate;
    private final LocalDate endDate;

    private final BigDecimal startingBalance;
    private final BigDecimal endingBalance;
    private final BigDecimal interest;
    private final BigDecimal fees;

    private final RewardSummary rewards;

    private final List<StatementLineItem> items;
    private final List<DailyBalanceEntry> dailyBalances;

    public MonthlyStatement(
            LocalDate startDate,
            LocalDate endDate,
            BigDecimal startingBalance,
            BigDecimal endingBalance,
            BigDecimal interest,
            BigDecimal fees,
            RewardSummary rewards
    ) {
        this.startDate = Objects.requireNonNull(startDate, "startDate cannot be null");
        this.endDate = Objects.requireNonNull(endDate, "endDate cannot be null");
        this.startingBalance = Objects.requireNonNull(startingBalance, "startingBalance cannot be null");
        this.endingBalance = Objects.requireNonNull(endingBalance, "endingBalance cannot be null");
        this.interest = Objects.requireNonNull(interest, "interest cannot be null");
        this.fees = Objects.requireNonNull(fees, "fees cannot be null");
        this.rewards = Objects.requireNonNull(rewards, "rewards cannot be null");

        this.items = new ArrayList<>();
        this.dailyBalances = new ArrayList<>();
    }

    public void addLineItem(StatementLineItem item) {
        Objects.requireNonNull(item, "item cannot be null");
        items.add(item);
    }

    public void addDailyBalance(DailyBalanceEntry entry) {
        Objects.requireNonNull(entry, "entry cannot be null");
        dailyBalances.add(entry);
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public BigDecimal getStartingBalance() {
        return startingBalance;
    }

    public BigDecimal getEndingBalance() {
        return endingBalance;
    }

    public BigDecimal getInterest() {
        return interest;
    }

    public BigDecimal getFees() {
        return fees;
    }

    public RewardSummary getRewards() {
        return rewards;
    }

    public List<StatementLineItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public List<DailyBalanceEntry> getDailyBalances() {
        return Collections.unmodifiableList(dailyBalances);
    }
}