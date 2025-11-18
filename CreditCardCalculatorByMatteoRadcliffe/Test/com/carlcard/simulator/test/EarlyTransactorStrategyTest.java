package com.carlcard.simulator.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.RewardSummary;
import com.carlcard.simulator.strategies.payment.EarlyTransactorStrategy;

public class EarlyTransactorStrategyTest {

    @Test
    public void testEarlyTransactorBehavior() {

        // Dummy MonthlyStatement
        MonthlyStatement stmt = new MonthlyStatement(
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2025, 1, 30),
                BigDecimal.ZERO,
                new BigDecimal("1000"),
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                new RewardSummary()
        );

        EarlyTransactorStrategy strategy = new EarlyTransactorStrategy();

        // Payment = full balance
        BigDecimal payment = strategy.computePayment(stmt);
        assertEquals(new BigDecimal("1000"), payment);

        // Payment date = day after statement end
        LocalDate expectedDate = LocalDate.of(2025, 1, 31);
        assertEquals(expectedDate, strategy.computePaymentDate(stmt));

        // Rewards are NOT applied to statement credit — ending balance stays the same
        assertDoesNotThrow(() -> strategy.applyRewards(null, stmt));
        assertEquals(new BigDecimal("1000"), stmt.getEndingBalance());
    }
}