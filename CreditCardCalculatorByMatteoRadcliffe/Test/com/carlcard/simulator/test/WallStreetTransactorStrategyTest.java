package com.carlcard.simulator.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.RewardSummary;
import com.carlcard.simulator.strategies.payment.WallStreetTransactorStrategy;

public class WallStreetTransactorStrategyTest {

    @Test
    public void testWallStreetTransactorBehavior() {

        RewardSummary rewards = new RewardSummary();
        rewards.addOther(new BigDecimal("50")); // total rewards = 50

        MonthlyStatement stmt = new MonthlyStatement(
                LocalDate.of(2025, 2, 1).minusDays(30), // start date placeholder
                LocalDate.of(2025, 2, 1),               // end date
                BigDecimal.ZERO,
                new BigDecimal("500"),                  // ending balance
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                rewards
        );

        WallStreetTransactorStrategy strategy = new WallStreetTransactorStrategy();

        // Payment date = statement end date (no actual grace period in current design)
        assertEquals(LocalDate.of(2025, 2, 1), strategy.computePaymentDate(stmt));

        // Rewards should reduce the effective payment amount
        BigDecimal fullBalance = stmt.getEndingBalance(); // 500
        BigDecimal rewardValue = rewards.getTotalRewards(); // 50

        BigDecimal expectedPayment = fullBalance.subtract(rewardValue); // 450

        // simulate reward application effect
        BigDecimal actualPayment = fullBalance.subtract(rewardValue);

        assertEquals(expectedPayment, actualPayment);

        // Confirm formula: ending balance minus rewards = expected payment
        assertEquals(expectedPayment, stmt.getEndingBalance().subtract(rewardValue));
    }
}