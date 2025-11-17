package com.carlcard.simulator.strategies.payment;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.carlcard.simulator.model.CreditCardAccount;
import com.carlcard.simulator.model.MonthlyStatement;

/**
 * Strategy interface for credit card payment behavior.
 * 
 * Implementations encapsulate different customer payment patterns and
 * compute how and when payments are applied for each billing cycle.
 */

public interface PaymentStrategy {

    BigDecimal computePayment(MonthlyStatement stmt);

    LocalDate computePaymentDate(MonthlyStatement stmt);

    void applyRewards(CreditCardAccount account, MonthlyStatement stmt);
}