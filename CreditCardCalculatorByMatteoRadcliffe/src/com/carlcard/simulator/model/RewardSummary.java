package com.carlcard.simulator.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Aggregates reward earnings and redemptions for a statement or simulation.
 * 
 * RewardSummary tracks category-level cash-back, total rewards, and how
 * rewards are applied (e.g., gift cards vs. statement credit).
 */

public final class RewardSummary {

    private BigDecimal groceriesRewards;
    private BigDecimal gasRewards;
    private BigDecimal otherRewards;
    private BigDecimal totalRewards;

    public RewardSummary() {
        this.groceriesRewards = BigDecimal.ZERO;
        this.gasRewards = BigDecimal.ZERO;
        this.otherRewards = BigDecimal.ZERO;
        this.totalRewards = BigDecimal.ZERO;
    }

    public void addGroceries(BigDecimal amt) {
        Objects.requireNonNull(amt, "amount cannot be null");
        groceriesRewards = groceriesRewards.add(amt);
        computeTotal();
    }

    public void addGas(BigDecimal amt) {
        Objects.requireNonNull(amt, "amount cannot be null");
        gasRewards = gasRewards.add(amt);
        computeTotal();
    }

    public void addOther(BigDecimal amt) {
        Objects.requireNonNull(amt, "amount cannot be null");
        otherRewards = otherRewards.add(amt);
        computeTotal();
    }

    private void computeTotal() {
        totalRewards = groceriesRewards
                .add(gasRewards)
                .add(otherRewards);
    }

    public BigDecimal getGroceriesRewards() {
        return groceriesRewards;
    }

    public BigDecimal getGasRewards() {
        return gasRewards;
    }

    public BigDecimal getOtherRewards() {
        return otherRewards;
    }

    public BigDecimal getTotalRewards() {
        return totalRewards;
    }
}