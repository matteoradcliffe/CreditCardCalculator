package com.carlcard.simulator.model;

import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;
import com.carlcard.simulator.io.CsvTransactionLoader;
import com.carlcard.simulator.io.CsvFormatException;
import com.carlcard.simulator.strategies.payment.PaymentStrategy;
import com.carlcard.simulator.strategies.payment.PaymentStrategyFactory;
import com.carlcard.simulator.strategies.interest.InterestCalculationStrategy;
import com.carlcard.simulator.strategies.interest.InterestStrategyFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.io.IOException;

/**
 * MVC model façade for the CarlCard simulator.
 */
public final class AccountModel {

    private final CreditCardAccount account;
    private AccountSimulationConfig config;
    private AccountSimulationResult lastResult;

    private final List<ModelListener> listeners = new ArrayList<>();

    public AccountModel(CreditCardAccount account, AccountSimulationConfig config) {
        this.account = Objects.requireNonNull(account);
        this.config = Objects.requireNonNull(config);
    }

    public void loadTransactions(String csvPath) {
        CsvTransactionLoader loader = new CsvTransactionLoader();
        try {
            List<Transaction> transactions = loader.load(csvPath);
            for (Transaction t : transactions) {
                account.addTransaction(t);
            }
            fireEvent(new ModelEvent(ModelEventType.FILE_LOADED, null));
        } 
        catch (IOException | CsvFormatException e) {
            fireEvent(new ModelEvent(ModelEventType.ERROR_OCCURRED, e));
        }
    }

    public void runSimulation() {
        // Build strategies
        PaymentStrategy payStrategy = PaymentStrategyFactory.create(config.getPaymentBehavior());
        InterestCalculationStrategy intStrategy = 
                InterestStrategyFactory.create(config.getInterestMethod());

        AccountSimulator simulator = new AccountSimulator(account, config);

        lastResult = simulator.runSimulation();

        fireEvent(new ModelEvent(ModelEventType.SIMULATION_COMPLETED, lastResult));
    }

    public AccountSimulationResult getLastResult() {
        return lastResult;
    }

    public void addListener(ModelListener listener) {
        listeners.add(Objects.requireNonNull(listener));
    }

    public void fireEvent(ModelEvent event) {
        for (ModelListener l : listeners) {
            l.modelChanged(event);
        }
    }
}