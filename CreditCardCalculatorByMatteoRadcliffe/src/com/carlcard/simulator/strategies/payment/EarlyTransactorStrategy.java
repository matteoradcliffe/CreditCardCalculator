package com.carlcard.simulator.strategies.payment;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.carlcard.simulator.model.CreditCardAccount;
import com.carlcard.simulator.model.MonthlyStatement;

/**
 * Payment strategy for an Early Transactor customer.
 * 
 * This strategy always pays the full statement balance one day after
 * the cycle ends, avoiding interest and using rewards only for gift cards.
 */

public final class EarlyTransactorStrategy implements PaymentStrategy {

    @Override
    public BigDecimal computePayment(MonthlyStatement stmt) {
        return stmt.getEndingBalance();
    }

    @Override
    public LocalDate computePaymentDate(MonthlyStatement stmt) {
        return stmt.getEndDate().plusDays(1);
    }

    @Override
    public void applyRewards(CreditCardAccount account, MonthlyStatement stmt) {
        // Early transactors redeem rewards externally (e.g., gift cards).
        // No statement credit is applied. Placeholder only.
    }
}