package com.carlcard.simulator.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import java.math.RoundingMode;

import com.carlcard.simulator.model.DailyBalanceEntry;
import com.carlcard.simulator.strategies.interest.AverageDailyBalanceInterestStrategy;

public class AverageDailyBalanceInterestStrategyTest {

    @Test
    public void testComputeInterest() {
        List<DailyBalanceEntry> dailyBalances = new ArrayList<>();

        // Example entries
        dailyBalances.add(new DailyBalanceEntry(java.time.LocalDate.of(2025, 1, 1), new BigDecimal("1000")));
        dailyBalances.add(new DailyBalanceEntry(java.time.LocalDate.of(2025, 1, 2), new BigDecimal("1200")));
        dailyBalances.add(new DailyBalanceEntry(java.time.LocalDate.of(2025, 1, 3), new BigDecimal("900")));

        BigDecimal apr = new BigDecimal("0.30"); // 30%

        // Manual expected:
        // average = (1000 + 1200 + 900) / 3 = 1033.333333...
        // monthly rate = apr / 12 = 0.30/12 = 0.025
        // expected interest = average * 0.025 = 25.83333...
        BigDecimal expected = new BigDecimal("1033.333333")
                .multiply(new BigDecimal("0.025"))
                .setScale(2, RoundingMode.HALF_UP);

        AverageDailyBalanceInterestStrategy strategy = new AverageDailyBalanceInterestStrategy();
        BigDecimal actual = strategy.computeInterest(dailyBalances, apr);

        // Use tolerance for rounding differences
        BigDecimal tolerance = new BigDecimal("0.01");

        assertEquals(0, expected.subtract(actual).abs().compareTo(tolerance),
                "Interest should match expected value within tolerance");
    }
}