package com.carlcard.simulator.view;

import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;

import com.carlcard.simulator.model.AccountSimulationResult;
import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;

/**
 * View panel displaying high-level account and simulation summary data.
 * 
 * AccountSummaryPanel listens for model events and shows metrics such as
 * total interest, total fees, and rewards earned.
 */

public final class AccountSummaryPanel extends JPanel implements ModelListener {

    private JLabel totalInterestLabel;
    private JLabel totalFeesLabel;
    private JLabel totalRewardsLabel;
    private JLabel finalBalanceLabel;

    public AccountSummaryPanel() {
        setLayout(new GridLayout(4, 1));

        totalInterestLabel = new JLabel("Total Interest: ");
        totalFeesLabel = new JLabel("Total Fees: ");
        totalRewardsLabel = new JLabel("Total Rewards: ");
        finalBalanceLabel = new JLabel("Final Balance: ");

        add(totalInterestLabel);
        add(totalFeesLabel);
        add(totalRewardsLabel);
        add(finalBalanceLabel);
    }

    @Override
    public void modelChanged(ModelEvent evt) {
        if (evt.getType() == ModelEventType.SIMULATION_COMPLETED) {
            Object payload = evt.getPayload();
            if (payload instanceof AccountSimulationResult) {
                AccountSimulationResult result = (AccountSimulationResult) payload;

                totalInterestLabel.setText("Total Interest: " + result.getTotalInterest());
                totalFeesLabel.setText("Total Fees: " + result.getTotalFees());
                totalRewardsLabel.setText("Total Rewards: " + result.getTotalRewards());
                finalBalanceLabel.setText("Final Balance: " + result.getFinalBalance());
            }
        }
    }
}