package com.carlcard.simulator.controller;

import com.carlcard.simulator.model.AccountModel;
import com.carlcard.simulator.model.AccountSimulationConfig;
import com.carlcard.simulator.model.AccountSimulationResult;
import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.AccountSimulator;

import java.math.BigDecimal;
import java.time.LocalDate; 
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class APRComparisonController {

    private final AccountModel model;

    // APR values to test (customize if you want)
    private static final BigDecimal[] APR_VALUES = {
            new BigDecimal("0.10"),
            new BigDecimal("0.15"),
            new BigDecimal("0.20"),
            new BigDecimal("0.25"),
            new BigDecimal("0.30")
    };

    public APRComparisonController(AccountModel model) {
        this.model = model;
    }

    /**
     * Runs simulations for each APR and collects the ending balance over time.
     */
    public Map<BigDecimal, List<MonthlyPoint>> collectAPRData() {

        Map<BigDecimal, List<MonthlyPoint>> map = new LinkedHashMap<>();
        AccountSimulationConfig baseConfig = model.getConfig();

        for (BigDecimal apr : APR_VALUES) {

            AccountSimulationConfig newConfig = baseConfig.copyWithApr(apr);

            // Reuse existing mechanism
            AccountSimulator simulator = new AccountSimulator(model.getAccount(), newConfig);
            AccountSimulationResult result = simulator.runSimulation();

            List<MonthlyPoint> points = new ArrayList<>();
            for (MonthlyStatement stmt : result.getStatements()) {
                points.add(new MonthlyPoint(
                        stmt.getEndDate(),
                        stmt.getEndingBalance()
                ));
            }

            map.put(apr, points);
        }

        return map;
    }

    public static final class MonthlyPoint {
        private final LocalDate date;
        private final BigDecimal value;

        public MonthlyPoint(LocalDate date, BigDecimal value) {
            this.date = date;
            this.value = value;
        }

        public LocalDate getDate() { return date; }
        public BigDecimal getValue() { return value; }
    }
}