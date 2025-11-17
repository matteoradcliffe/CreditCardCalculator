package com.carlcard.simulator.strategies.payment;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.carlcard.simulator.model.CreditCardAccount;
import com.carlcard.simulator.model.MonthlyStatement;

/**
 * Payment strategy for a Heavy Revolver customer.
 * 
 * This strategy pays the minimum payment each month, with one payment in
 * each six-month cycle made late, incurring late fees and triggering a
 * penalty APR as specified by the account configuration.
 */

public final class HeavyRevolverStrategy implements PaymentStrategy {

    private int monthCounter = 0;
    private boolean accountInGoodStanding = true;

    @Override
    public BigDecimal computePayment(MonthlyStatement stmt) {
        monthCounter++;

        // Always minimum payment (placeholder)
        return BigDecimal.valueOf(25);
    }

    @Override
    public LocalDate computePaymentDate(MonthlyStatement stmt) {
        // Every 6th month = late by 5 days
        if (monthCounter % 6 == 0) {
            accountInGoodStanding = false;
            return stmt.getEndDate().plusDays(5);
        }

        accountInGoodStanding = true;
        return stmt.getEndDate();
    }

    @Override
    public void applyRewards(CreditCardAccount account, MonthlyStatement stmt) {
        // Rewards only when in good standing
        if (!accountInGoodStanding) {
            // Rewards forfeited / not applied (placeholder)
            return;
        }

        // Heavy revolvers do not use rewards as statement credit
        // They accumulate for later redemption
        // Placeholder — no direct mutation here
    }
}