package com.carlcard.simulator.strategies.payment;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.carlcard.simulator.model.CreditCardAccount;
import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.RewardSummary;

/**
 * Payment strategy for a Wall Street Transactor customer.
 * 
 * This strategy pays the full statement balance on the due date and
 * applies rewards each month as statement credit that reduces the bill.
 */

public final class WallStreetTransactorStrategy implements PaymentStrategy {

    @Override
    public BigDecimal computePayment(MonthlyStatement stmt) {
        return stmt.getEndingBalance();
    }

    @Override
    public LocalDate computePaymentDate(MonthlyStatement stmt) {
        return stmt.getEndDate(); // due date = statement end date
    }

    @Override
    public void applyRewards(CreditCardAccount account, MonthlyStatement stmt) {
        // Apply rewards as statement credit
        RewardSummary rewards = stmt.getRewards();
        BigDecimal credit = rewards.getTotalRewards();

        // Placeholder: Real logic will adjust account balance next wave
        // For now, we simply note that rewards reduce the ending balance
        BigDecimal newEnding = stmt.getEndingBalance().subtract(credit);

        // No mutation allowed — in Wave 2 this will be handled
        // through a builder or statement calculator.
    }
}