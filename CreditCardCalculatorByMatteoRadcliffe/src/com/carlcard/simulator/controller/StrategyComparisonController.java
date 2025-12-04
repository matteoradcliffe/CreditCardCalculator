package com.carlcard.simulator.controller;

import com.carlcard.simulator.model.AccountModel;
import com.carlcard.simulator.model.AccountSimulationResult;
import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.strategies.payment.PaymentBehaviorType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class StrategyComparisonController {

    private final AccountModel model;

    public StrategyComparisonController(AccountModel model) {
        this.model = model;
    }

    /**
     * Runs a simulation for each payment strategy and returns
     * the monthly ending balances for each strategy
     */
    public Map<PaymentBehaviorType, List<MonthlyPoint>> collectStrategyData() {

        Map<PaymentBehaviorType, List<MonthlyPoint>> data =
                new EnumMap<>(PaymentBehaviorType.class);

        for (PaymentBehaviorType behavior : PaymentBehaviorType.values()) {

            AccountSimulationResult result =
                    model.runSimulationForStrategy(behavior);

            List<MonthlyPoint> points = new ArrayList<>();

            for (MonthlyStatement stmt : result.getStatements()) {
                LocalDate date = stmt.getEndDate();
                BigDecimal value = stmt.getEndingBalance();

                points.add(new MonthlyPoint(date, value));
            }

            data.put(behavior, points);
        }

        return data;
    }

    /**
     * A simple record like structure to hold (date, value) pairs
     */
    public static final class MonthlyPoint {
        private final LocalDate date;
        private final BigDecimal value;

        public MonthlyPoint(LocalDate date, BigDecimal value) {
            this.date = date;
            this.value = value;
        }

        public LocalDate getDate() {
            return date;
        }

        public BigDecimal getValue() {
            return value;
        }
    }
}