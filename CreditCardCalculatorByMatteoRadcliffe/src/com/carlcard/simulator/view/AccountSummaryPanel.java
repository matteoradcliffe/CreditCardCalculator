package com.carlcard.simulator.view;

import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;

import com.carlcard.simulator.controller.MainController;
import com.carlcard.simulator.model.AccountModel;
import com.carlcard.simulator.model.AccountSimulationResult;
import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;

/**
 * View panel displaying high-level account and simulation summary data.
 * 
 * AccountSummaryPanel listens for model events and updates summary fields
 * such as total interest, fees, rewards, and final balance.
 */
public final class AccountSummaryPanel extends JPanel implements ModelListener {

    private final MainController controller;
    private final AccountModel model;

    private JLabel totalInterestLabel;
    private JLabel totalFeesLabel;
    private JLabel totalRewardsLabel;
    private JLabel finalBalanceLabel;

    public AccountSummaryPanel(MainController controller) {
        this.controller = controller;
        this.model = controller.getModel();
        
        setLayout(new GridLayout(4, 1));

        totalInterestLabel = new JLabel("Total Interest: ");
        totalFeesLabel = new JLabel("Total Fees: ");
        totalRewardsLabel = new JLabel("Total Rewards: ");
        finalBalanceLabel = new JLabel("Final Balance: ");

        add(totalInterestLabel);
        add(totalFeesLabel);
        add(totalRewardsLabel);
        add(finalBalanceLabel);

        // Register as model listener
        model.addListener(this);
    }

    /**
     * Refreshes panel contents by pulling the latest result from the model.
     */
    public void refresh() {
        AccountSimulationResult result = model.getLastResult();
        if (result != null) {
            totalInterestLabel.setText("Total Interest: " + result.getTotalInterest());
            totalFeesLabel.setText("Total Fees: " + result.getTotalFees());
            totalRewardsLabel.setText("Total Rewards: " + result.getTotalRewards());
            finalBalanceLabel.setText("Final Balance: " + result.getFinalBalance());
        }

        revalidate();
        repaint();
    }

    @Override
    public void modelChanged(ModelEvent evt) {
        ModelEventType type = evt.getType();

        switch (type) {
            case SIMULATION_COMPLETED:
            case STATEMENT_SELECTED:
            case FILE_LOADED:
                refresh();
                break;
            default:
                break;
        }
    }
}