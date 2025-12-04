package com.carlcard.simulator.controller;

import com.carlcard.simulator.controller.APRComparisonController;
import com.carlcard.simulator.view.APRComparisonView;
import com.carlcard.simulator.model.AccountModel;
import com.carlcard.simulator.view.StrategyComparisonView;
/**
 * Top-level controller coordinating the main application workflow.
 * 
 * MainController wires sub-controllers, responds to high-level user
 * actions, and delegates to the AccountModel for simulation operations.
 */

public final class MainController {
	
	
	
	private final AccountModel model;
	private final APRComparisonController aprComparisonController;
	private final StrategyComparisonController strategyComparisonController;
    private final FileController fileController;
    private final SimulationController simulationController;
    private final StatementNavigationController navigationController;

    public MainController(AccountModel model) {
        this.model = model;
        
        this.aprComparisonController = new APRComparisonController(model);
        this.strategyComparisonController = new StrategyComparisonController(model);
        this.fileController = new FileController(model);
        this.simulationController = new SimulationController(model);
        this.navigationController = new StatementNavigationController(model);
    }
    
    public void showStrategyComparison() {
        var data = strategyComparisonController.collectStrategyData();
        StrategyComparisonView view = new StrategyComparisonView(data);
        view.setVisible(true);
    }

    public FileController getFileController() {
        return fileController;
    }

    public SimulationController getSimulationController() {
        return simulationController;
    }

    public StatementNavigationController getNavigationController() {
        return navigationController;
    }
    
    public AccountModel getModel() {
        return model;
    }
    
    public void showAPRComparison() {
        var data = aprComparisonController.collectAPRData();
        APRComparisonView view = new APRComparisonView(data);
        view.setVisible(true);
    }
    
}