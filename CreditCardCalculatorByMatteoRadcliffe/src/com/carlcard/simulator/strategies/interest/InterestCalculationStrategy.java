package com.carlcard.simulator.strategies.interest;

import java.math.BigDecimal;
import java.util.List;

import com.carlcard.simulator.model.DailyBalanceEntry;

/**
 * Strategy interface for credit card interest calculation.
 * 
 * Implementations compute interest for a billing cycle based on daily
 * balances and the configured interest method.
 */

public interface InterestCalculationStrategy {

    BigDecimal computeInterest(List<DailyBalanceEntry> dailyBalances, BigDecimal apr);
}