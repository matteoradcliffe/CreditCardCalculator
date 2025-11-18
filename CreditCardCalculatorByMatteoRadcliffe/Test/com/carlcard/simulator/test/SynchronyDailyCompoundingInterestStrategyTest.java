package com.carlcard.simulator.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.carlcard.simulator.model.DailyBalanceEntry;
import com.carlcard.simulator.strategies.interest.SynchronyDailyCompoundingInterestStrategy;

public class SynchronyDailyCompoundingInterestStrategyTest {

    @Test
    public void testComputeInterest() {

        List<DailyBalanceEntry> dailyBalances = new ArrayList<>();

        // simple 3-day example
        dailyBalances.add(new DailyBalanceEntry(LocalDate.of(2025, 1, 1), new BigDecimal("1000")));
        dailyBalances.add(new DailyBalanceEntry(LocalDate.of(2025, 1, 2), new BigDecimal("1100")));
        dailyBalances.add(new DailyBalanceEntry(LocalDate.of(2025, 1, 3), new BigDecimal("900")));

        BigDecimal apr = new BigDecimal("0.30"); // 30%

        // Expected (approx):
        // dailyRate = apr / 365
        BigDecimal dailyRate = apr.divide(new BigDecimal("365"), 10, RoundingMode.HALF_UP);

        // interest = sum(balance * dailyRate)
        BigDecimal expected =
                new BigDecimal("1000").multiply(dailyRate)
                .add(new BigDecimal("1100").multiply(dailyRate))
                .add(new BigDecimal("900").multiply(dailyRate));

        SynchronyDailyCompoundingInterestStrategy strategy =
                new SynchronyDailyCompoundingInterestStrategy();

        BigDecimal actual = strategy.computeInterest(dailyBalances, apr);

        BigDecimal tolerance = new BigDecimal("0.01");

        assertEquals(0, expected.subtract(actual).abs().compareTo(tolerance),
                "Interest should be within tolerance of expected value.");
    }
}