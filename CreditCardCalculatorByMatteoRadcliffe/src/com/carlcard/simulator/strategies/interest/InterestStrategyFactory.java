package com.carlcard.simulator.strategies.interest;

/**
 * Factory for creating InterestCalculationStrategy instances.
 * 
 * Encapsulates the mapping from InterestMethodType and configuration
 * to the correct interest strategy implementation.
 */

public final class InterestStrategyFactory {

    private InterestStrategyFactory() {
        // prevent instantiation
    }

    public static InterestCalculationStrategy create(InterestMethodType type) {
        switch (type) {
            case AVERAGE_DAILY_BALANCE:
                return new AverageDailyBalanceInterestStrategy();
            case SYNCHRONY_DAILY_COMPOUNDING:
                return new SynchronyDailyCompoundingInterestStrategy();
            default:
                throw new IllegalArgumentException("Unknown InterestMethodType: " + type);
        }
    }
}