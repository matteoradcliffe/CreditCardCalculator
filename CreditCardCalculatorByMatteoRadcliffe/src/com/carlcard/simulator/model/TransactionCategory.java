package com.carlcard.simulator.model;

/**
 * Enumeration of supported transaction categories (e.g., groceries, gas, other).
 * 
 * Categories are used to apply different cash-back reward percentages.
 */


public enum TransactionCategory {
    GROCERIES(0.03),
    GAS(0.02),
    OTHER(0.01);

    private final double rewardRate;

    TransactionCategory(double rewardRate) {
        this.rewardRate = rewardRate;
    }

    public double getRewardRate() {
        return rewardRate;
    }

    public double calculateRewards(double amount) {
        return amount * rewardRate;
    }
}