package com.carlcard.simulator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Core simulation engine for the credit card account.
 * 
 * AccountSimulator drives the progression through days and billing cycles,
 * applying payment and interest strategies to produce a simulation result.
 */

public final class AccountSimulator {

    private final CreditCardAccount account;
    private final AccountSimulationConfig config;

    public AccountSimulator(CreditCardAccount account, AccountSimulationConfig config) {
        this.account = Objects.requireNonNull(account, "account cannot be null");
        this.config = Objects.requireNonNull(config, "config cannot be null");
    }

    public AccountSimulationResult runSimulation() {

        List<MonthlyStatement> statements = new ArrayList<>();

        PaymentStrategy paymentStrategy =
                PaymentStrategyFactory.create(config.getPaymentBehavior());

        InterestCalculationStrategy interestStrategy =
                InterestCalculationStrategyFactory.create(config.getInterestMethod());

        // Placeholder for looping over 12 months
        for (int month = 1; month <= 12; month++) {

            MonthlyStatement stmt = generateMonthlyStatement(month);

            applyPaymentStrategy(stmt, paymentStrategy);
            applyInterestStrategy(stmt, interestStrategy);

            statements.add(stmt);
        }

        // Placeholder summary values
        return new AccountSimulationResult(
                statements,
                /* totalInterest */ statements.stream()
                        .map(MonthlyStatement::getInterest)
                        .reduce(BigDecimal.ZERO, BigDecimal::add),
                /* totalFees */ statements.stream()
                        .map(MonthlyStatement::getFees)
                        .reduce(BigDecimal.ZERO, BigDecimal::add),
                /* totalRewards */ statements.stream()
                        .map(s -> s.getRewards().getTotalRewards())
                        .reduce(BigDecimal.ZERO, BigDecimal::add),
                /* finalBalance */ statements.get(statements.size() - 1).getEndingBalance()
        );
    }

    private MonthlyStatement generateMonthlyStatement(int month) {
        // Placeholder — Wave 2 will implement full logic

        return new MonthlyStatement(
                /* startDate */ null,
                /* endDate */ null,
                /* startingBalance */ BigDecimal.ZERO,
                /* endingBalance */ BigDecimal.ZERO,
                /* interest */ BigDecimal.ZERO,
                /* fees */ BigDecimal.ZERO,
                /* rewards */ new RewardSummary()
        );
    }

    private void applyPaymentStrategy(MonthlyStatement stmt, PaymentStrategy strategy) {
        // Placeholder — Wave 2 logic
        Objects.requireNonNull(stmt);
        Objects.requireNonNull(strategy);
    }

    private void applyInterestStrategy(MonthlyStatement stmt, InterestCalculationStrategy strategy) {
        // Placeholder — Wave 2 logic
        Objects.requireNonNull(stmt);
        Objects.requireNonNull(strategy);
    }
}