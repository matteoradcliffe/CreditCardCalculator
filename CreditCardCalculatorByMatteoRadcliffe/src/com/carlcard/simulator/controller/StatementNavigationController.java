package com.carlcard.simulator.controller;

import com.carlcard.simulator.model.AccountModel;
import com.carlcard.simulator.model.AccountSimulationResult;
import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;

/**
 * Controller for navigating between monthly statements and views.
 * 
 * This controller updates the selected statement in the model and
 * instructs the views to display the corresponding details.
 */

public final class StatementNavigationController {

    private final AccountModel model;
    private int currentIndex = 0;

    public StatementNavigationController(AccountModel model) {
        this.model = model;
    }

    public void nextStatement() {
        AccountSimulationResult result = model.getLastResult();
        if (result == null) return;

        int total = result.getStatements().size();
        if (total == 0) return;

        currentIndex = Math.min(currentIndex + 1, total - 1);

        fireCurrentStatementEvent();
    }

    public void previousStatement() {
        AccountSimulationResult result = model.getLastResult();
        if (result == null) return;

        currentIndex = Math.max(currentIndex - 1, 0);

        fireCurrentStatementEvent();
    }

    public void goToStatement(int index) {
        AccountSimulationResult result = model.getLastResult();
        if (result == null) return;

        int total = result.getStatements().size();
        if (total == 0) return;

        currentIndex = Math.max(0, Math.min(index, total - 1));

        fireCurrentStatementEvent();
    }

    private void fireCurrentStatementEvent() {
        AccountSimulationResult result = model.getLastResult();
        if (result == null) return;

        MonthlyStatement stmt = result.getStatements().get(currentIndex);

        model.fireEvent(new ModelEvent(ModelEventType.STATEMENT_SELECTED, stmt));
    }
}