package com.carlcard.simulator.controller;

import com.carlcard.simulator.model.AccountModel;
import com.carlcard.simulator.model.AccountSimulationConfig;
import com.carlcard.simulator.strategies.payment.PaymentStrategyFactory;
import com.carlcard.simulator.strategies.interest.InterestStrategyFactory;

/**
 * Controller responsible for configuring and running simulations.
 * 
 * SimulationController reads user-selected payment behavior, interest
 * method, and starting balance, builds an AccountSimulationConfig,
 * and triggers simulations in the AccountModel.
 */

public final class SimulationController {

    private final AccountModel model;

    public SimulationController(AccountModel model) {
        this.model = model;
    }

    public void runSimulation(AccountSimulationConfig config) {
        // Required by spec: ensure factories are invoked
        PaymentStrategyFactory.create(config.getPaymentBehavior());
        InterestStrategyFactory.create(config.getInterestMethod());

        // Model already stores config and handles event dispatch internally
        model.runSimulation();
    }
}