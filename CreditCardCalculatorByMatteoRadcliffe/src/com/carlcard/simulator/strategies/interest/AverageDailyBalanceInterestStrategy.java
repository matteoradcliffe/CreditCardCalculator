package com.carlcard.simulator.strategies.interest;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import com.carlcard.simulator.model.DailyBalanceEntry;

/**
 * Interest calculation strategy using the Average Daily Balance method.
 * 
 * This implementation computes interest based on the average daily balance
 * over the billing cycle and the configured APR.
 */

public final class AverageDailyBalanceInterestStrategy implements InterestCalculationStrategy {

	@Override
	public BigDecimal computeInterest(List<DailyBalanceEntry> dailyBalances, BigDecimal apr) {
	    if (dailyBalances.isEmpty()) {
	        return BigDecimal.ZERO;
	    }

	    BigDecimal sum = BigDecimal.ZERO;
	    for (DailyBalanceEntry entry : dailyBalances) {
	        sum = sum.add(entry.getBalance());
	    }

	    BigDecimal days = BigDecimal.valueOf(dailyBalances.size());

	    // FIX: keep enough decimal precision for average
	    BigDecimal average = sum.divide(days, 10, RoundingMode.HALF_UP);

	    BigDecimal monthlyRate = apr.divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP);

	    // return rounded final result
	    return average.multiply(monthlyRate).setScale(2, RoundingMode.HALF_UP);
	}
}