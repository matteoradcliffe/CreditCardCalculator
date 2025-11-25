package com.carlcard.simulator.strategies.interest;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import com.carlcard.simulator.model.DailyBalanceEntry;

/**
 * Interest calculation strategy for the Synchrony daily compounding method.
 * 
 * This implementation compounds interest daily according to the Synchrony
 * Bank agreement described in the project specification.
 */

public final class SynchronyDailyCompoundingInterestStrategy implements InterestCalculationStrategy {

	@Override
	public BigDecimal computeInterest(List<DailyBalanceEntry> dailyBalances, BigDecimal apr) {
	    if (dailyBalances.isEmpty()) {
	        return BigDecimal.ZERO;
	    }

	    BigDecimal dailyRate =
	            apr.divide(BigDecimal.valueOf(365), 10, RoundingMode.HALF_UP);

	    BigDecimal interest = BigDecimal.ZERO;

	    for (DailyBalanceEntry entry : dailyBalances) {
	        interest = interest.add(
	                entry.getBalance().multiply(dailyRate)
	        );
	    }

	    // Round final computed interest to cents
	    return interest.setScale(2, RoundingMode.HALF_UP);
	}
}