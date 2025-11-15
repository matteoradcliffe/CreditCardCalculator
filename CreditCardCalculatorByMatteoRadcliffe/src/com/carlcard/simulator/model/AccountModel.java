package com.carlcard.simulator.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * MVC model façade for the CarlCard simulator.
 * 
 * AccountModel encapsulates the account data, simulation configuration,
 * and latest results. It exposes high-level operations to controllers and
 * notifies registered ModelListeners when the model changes.
 */

public final class AccountModel {

    private final CreditCardAccount account;
    private final AccountSimulationConfig config;

    private AccountSimulationResult lastResult;

    private final List<ModelListener> listeners;

    public AccountModel(CreditCardAccount account, AccountSimulationConfig config) {
        this.account = Objects.requireNonNull(account, "account cannot be null");
        this.config = Objects.requireNonNull(config, "config cannot be null");
        this.listeners = new ArrayList<>();
    }

    public void loadTransactions(String csvPath) {
        Objects.requireNonNull(csvPath, "csvPath cannot be null");

        try (BufferedReader br = new BufferedReader(new FileReader(csvPath))) {
            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                LocalDate date = LocalDate.parse(parts[0].trim());
                BigDecimal amount = new BigDecimal(parts[1].trim());
                TransactionCategory category = TransactionCategory.valueOf(parts[2].trim().toUpperCase());

                Transaction t = new Transaction(
                        date,
                        amount.doubleValue(),
                        category.name(),
                        TransactionType.PURCHASE.name()
                );

                account.addTransaction(t);
            }

            fireEvent(ModelEvent.TRANSACTIONS_LOADED);

        } catch (Exception e) {
            fireEvent(ModelEvent.ERROR);
        }
    }

    public void runSimulation() {
        AccountSimulator simulator = new AccountSimulator(account, config);
        lastResult = simulator.runSimulation();

        fireEvent(ModelEvent.SIMULATION_COMPLETE);
    }

    public void addListener(ModelListener l) {
        listeners.add(Objects.requireNonNull(l));
    }

    private void fireEvent(ModelEvent evt) {
        for (ModelListener l : listeners) {
            l.handleEvent(evt);
        }
    }

    public AccountSimulationResult getLastResult() {
        return lastResult;
    }
}