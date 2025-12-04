package com.carlcard.simulator.model;

import java.math.BigDecimal;
import java.util.Objects;
import com.carlcard.simulator.strategies.payment.PaymentBehaviorType;
import com.carlcard.simulator.strategies.interest.InterestMethodType;

/**
 * Configuration object describing the parameters for a simulation run.
 * 
 * AccountSimulationConfig captures payment behavior, interest method,
 * starting balance, APRs, and input file information in a single place.
 */

public final class AccountSimulationConfig {

    private final PaymentBehaviorType paymentBehavior;
    private final InterestMethodType interestMethod;

    private final BigDecimal startingBalance;
    private final BigDecimal apr;
    private final BigDecimal penaltyApr;

    private final String csvFilePath;

    public AccountSimulationConfig(
            PaymentBehaviorType paymentBehavior,
            InterestMethodType interestMethod,
            BigDecimal startingBalance,
            BigDecimal apr,
            BigDecimal penaltyApr,
            String csvFilePath
    ) {
        this.paymentBehavior = Objects.requireNonNull(paymentBehavior, "paymentBehavior cannot be null");
        this.interestMethod = Objects.requireNonNull(interestMethod, "interestMethod cannot be null");
        this.startingBalance = Objects.requireNonNull(startingBalance, "startingBalance cannot be null");
        this.apr = Objects.requireNonNull(apr, "apr cannot be null");
        this.penaltyApr = Objects.requireNonNull(penaltyApr, "penaltyApr cannot be null");
        this.csvFilePath = Objects.requireNonNull(csvFilePath, "csvFilePath cannot be null");
    }

    public PaymentBehaviorType getPaymentBehavior() {
        return paymentBehavior;
    }

    public InterestMethodType getInterestMethod() {
        return interestMethod;
    }

    public BigDecimal getStartingBalance() {
        return startingBalance;
    }

    public BigDecimal getApr() {
        return apr;
    }

    public BigDecimal getPenaltyApr() {
        return penaltyApr;
    }

    public String getCsvFilePath() {
        return csvFilePath;
    }
    
    public AccountSimulationConfig copyWithPaymentBehavior(PaymentBehaviorType newBehavior) {
        return new AccountSimulationConfig(
                newBehavior,
                this.interestMethod,
                this.startingBalance,
                this.apr,
                this.penaltyApr,
                this.csvFilePath
        );
    }
    
    public AccountSimulationConfig copyWithApr(BigDecimal newApr) {
        return new AccountSimulationConfig(
                this.paymentBehavior,
                this.interestMethod,
                this.startingBalance,
                newApr,
                this.penaltyApr,
                this.csvFilePath
        );
    }
}