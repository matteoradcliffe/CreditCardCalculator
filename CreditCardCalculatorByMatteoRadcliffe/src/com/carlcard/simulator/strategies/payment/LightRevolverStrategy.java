package com.carlcard.simulator.strategies.payment;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.carlcard.simulator.model.CreditCardAccount;
import com.carlcard.simulator.model.MonthlyStatement;

/**
 * Payment strategy for a Light Revolver customer.
 * 
 * This strategy pays only the minimum payment for five months and then
 * pays the full statement balance in the sixth month, repeating this cycle.
 */

public final class LightRevolverStrategy implements PaymentStrategy {

    private int monthCounter = 0;

    @Override
    public BigDecimal computePayment(MonthlyStatement stmt) {
        monthCounter++;

        // Months 1–5: pay minimum payment
        if (monthCounter <= 5) {
            // Placeholder minimum payment logic
            return BigDecimal.valueOf(25);
        }

        // Month 6: full balance payoff
        if (monthCounter == 6) {
            return stmt.getEndingBalance();
        }

        // After month 6, reset cycle
        monthCounter = 1;
        return BigDecimal.valueOf(25);
    }

    @Override
    public LocalDate computePaymentDate(MonthlyStatement stmt) {
        return stmt.getEndDate(); // due date
    }

    @Override
    public void applyRewards(CreditCardAccount account, MonthlyStatement stmt) {
        // Light revolvers redeem rewards externally (gift cards).
        // No statement credit.
        // Placeholder only.
    }
}