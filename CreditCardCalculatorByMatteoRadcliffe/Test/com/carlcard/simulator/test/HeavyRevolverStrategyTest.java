package com.carlcard.simulator.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.RewardSummary;
import com.carlcard.simulator.strategies.payment.HeavyRevolverStrategy;

public class HeavyRevolverStrategyTest {

    @Test
    public void testHeavyRevolverStrategy() throws Exception {

        HeavyRevolverStrategy strategy = new HeavyRevolverStrategy();

        // Dummy MonthlyStatement
        MonthlyStatement stmt = new MonthlyStatement(
                LocalDate.of(2025, 3, 1).minusDays(30),
                LocalDate.of(2025, 3, 1),
                BigDecimal.ZERO,
                new BigDecimal("2000"),
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                new RewardSummary()
        );

        // Minimum payment = placeholder 25 each month for months 1–5
        for (int month = 1; month <= 5; month++) {
            BigDecimal payment = strategy.computePayment(stmt);
            assertEquals(new BigDecimal("25"), payment, "Should always return minimum payment");

            LocalDate paymentDate = strategy.computePaymentDate(stmt);
            assertEquals(stmt.getEndDate(), paymentDate, "Months 1–5 should pay on time");
        }

        // 6th month → late payment by 5 days
        BigDecimal paymentMonth6 = strategy.computePayment(stmt);
        assertEquals(new BigDecimal("25"), paymentMonth6, "Still minimum payment");

        LocalDate paymentDateMonth6 = strategy.computePaymentDate(stmt);
        assertEquals(stmt.getEndDate().plusDays(5), paymentDateMonth6,
                "Month 6 should be paid 5 days late");

        // Validate penalty APR trigger via reflection of accountInGoodStanding flag
        Field field = HeavyRevolverStrategy.class.getDeclaredField("accountInGoodStanding");
        field.setAccessible(true);
        boolean goodStanding = (boolean) field.get(strategy);

        assertTrue(!goodStanding, "Late month should mark account as NOT in good standing (placeholder for penalty APR)");
    }
}