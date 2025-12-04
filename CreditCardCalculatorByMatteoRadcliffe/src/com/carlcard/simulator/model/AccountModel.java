package com.carlcard.simulator.model;

import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;
import com.carlcard.simulator.io.CsvTransactionLoader;
import com.carlcard.simulator.io.CsvFormatException;
import com.carlcard.simulator.strategies.payment.PaymentBehaviorType;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.io.IOException;

public final class AccountModel {

    private final CreditCardAccount account;
    private AccountSimulationConfig config;
    private AccountSimulationResult lastResult;

    private final List<ModelListener> listeners = new ArrayList<>();

    private String csvPath;

    public AccountModel(CreditCardAccount account) {
        this.account = Objects.requireNonNull(account);
    }

    public void setCsvPath(String path) {
        this.csvPath = path;
    }

    public void setConfig(AccountSimulationConfig newConfig) {
        this.config = Objects.requireNonNull(newConfig);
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

    public void runSimulation(AccountSimulationConfig config) {
        Objects.requireNonNull(config);

        this.config = config;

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
    
    public AccountSimulationResult runSimulationForStrategy(PaymentBehaviorType behavior) {
        if (this.config == null) {
            throw new IllegalStateException("Simulation config is not set.");
        }

        AccountSimulationConfig strategyConfig =
                this.config.copyWithPaymentBehavior(behavior);

        AccountSimulator simulator =
                new AccountSimulator(this.account, strategyConfig);

        return simulator.runSimulation();
    }
    public AccountSimulationConfig getConfig() {
        return this.config;
    }
    
    public CreditCardAccount getAccount() {
        return this.account;
    }

    public void fireEvent(ModelEvent event) {
        for (ModelListener l : listeners) {
            l.modelChanged(event);
        }
    }
}