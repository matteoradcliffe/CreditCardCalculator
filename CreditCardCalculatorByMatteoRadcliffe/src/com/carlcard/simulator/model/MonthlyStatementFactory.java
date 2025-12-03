package com.carlcard.simulator.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * factory class responsible for creating MonthlyStatement objects.
 * 
 * This class is extracted from AccountSimulator so that the simulator
 * only coordinates the simulation. This factory handles the details
 * of constructing monthly statements (date ranges, placeholders, etc.).
 */
public class MonthlyStatementFactory {
	
	public MonthlyStatement generateStatement(
			CreditCardAccount account,
			AccountSimulationConfig config,
			int monthIndex,
			LocalDate yearStart) {
		LocalDate start = yearStart.plusMonths(monthIndex);
        LocalDate end = start.plusDays(29); // simple 30-day cycle

        return new MonthlyStatement(
                start,
                end,
                BigDecimal.ZERO,   // placeholder starting balance
                BigDecimal.ZERO,   // placeholder ending balance
                BigDecimal.ZERO,   // interest
                BigDecimal.ZERO,   // fees
                new RewardSummary()
        );
	}
}
