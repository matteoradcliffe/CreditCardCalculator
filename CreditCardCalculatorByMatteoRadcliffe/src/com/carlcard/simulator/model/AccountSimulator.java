package com.carlcard.simulator.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.carlcard.simulator.strategies.payment.PaymentStrategy;
import com.carlcard.simulator.strategies.payment.PaymentStrategyFactory;
import com.carlcard.simulator.strategies.interest.InterestCalculationStrategy;
import com.carlcard.simulator.strategies.interest.InterestStrategyFactory;

/**
 * Core simulation engine for the credit card account.
 * 
 * AccountSimulator drives the progression through days and billing cycles,
 * applying payment and interest strategies to produce a simulation result.
 */
public final class AccountSimulator {

    private final CreditCardAccount account;
    private final AccountSimulationConfig config;
    private final MonthlyStatementFactory statementFactory;

    public AccountSimulator(CreditCardAccount account, AccountSimulationConfig config) {
        this.account = Objects.requireNonNull(account, "account cannot be null");
        this.config = Objects.requireNonNull(config, "config cannot be null");
        this.statementFactory = new MonthlyStatementFactory();
    }

    public AccountSimulationResult runSimulation() {

        List<MonthlyStatement> statements = new ArrayList<>();

        PaymentStrategy paymentStrategy =
                PaymentStrategyFactory.create(config.getPaymentBehavior());

        InterestCalculationStrategy interestStrategy =
                InterestStrategyFactory.create(config.getInterestMethod());

        // Simulate a 12-month cycle (placeholder logic)
        LocalDate yearStart = LocalDate.of(2025, 1, 1);

        for (int month = 0; month < 12; month++) {
            MonthlyStatement stmt = generateMonthlyStatement(month, yearStart);

            applyPaymentStrategy(stmt, paymentStrategy);
            applyInterestStrategy(stmt, interestStrategy);

            statements.add(stmt);
        }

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
                /* finalBalance */ statements
                        .get(statements.size() - 1)
                        .getEndingBalance()
        );
    }

    private MonthlyStatement generateMonthlyStatement(int monthIndex, LocalDate yearStart) {

        LocalDate start = yearStart.plusMonths(monthIndex);
        LocalDate end = start.plusDays(29); // simple 30-day cycle placeholder

        return new MonthlyStatement(
                start,
                end,
                BigDecimal.ZERO,   // placeholder starting balance
                BigDecimal.ZERO,   // placeholder ending balance
                BigDecimal.ZERO,   // interest
                BigDecimal.ZERO,   // fees
                new RewardSummary()
        );
    }

    private void applyPaymentStrategy(MonthlyStatement stmt, PaymentStrategy strategy) {
        // Placeholder logic for now
        Objects.requireNonNull(stmt);
        Objects.requireNonNull(strategy);
    }

    private void applyInterestStrategy(MonthlyStatement stmt, InterestCalculationStrategy strategy) {
        // Placeholder logic for now
        Objects.requireNonNull(stmt);
        Objects.requireNonNull(strategy);
    }
}