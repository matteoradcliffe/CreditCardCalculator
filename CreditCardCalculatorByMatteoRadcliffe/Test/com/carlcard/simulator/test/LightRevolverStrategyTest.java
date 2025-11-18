package com.carlcard.simulator.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.RewardSummary;
import com.carlcard.simulator.strategies.payment.LightRevolverStrategy;

public class LightRevolverStrategyTest {

    @Test
    public void testLightRevolverPaymentCycle() {

        LightRevolverStrategy strategy = new LightRevolverStrategy();

        // Dummy MonthlyStatement (balance = 1000)
        MonthlyStatement stmt = new MonthlyStatement(
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2025, 1, 30),
                BigDecimal.ZERO,
                new BigDecimal("1000"),
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                new RewardSummary()
        );

        // First 5 months → minimum payment (placeholder amount of 25)
        for (int month = 1; month <= 5; month++) {
            BigDecimal payment = strategy.computePayment(stmt);
            assertEquals(new BigDecimal("25"), payment,
                    "Month " + month + " should return minimum payment");
        }

        // 6th month → full balance payoff
        BigDecimal paymentMonth6 = strategy.computePayment(stmt);
        assertEquals(new BigDecimal("1000"), paymentMonth6,
                "Month 6 should return full balance payment");
    }
}