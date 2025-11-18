package com.carlcard.simulator.view;

import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;

import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;

/**
 * View panel showing detailed information for a single monthly statement.
 * 
 * StatementDetailPanel presents balances, interest, fees, rewards, and
 * minimum payment for the currently selected cycle.
 */

public final class StatementDetailPanel extends JPanel implements ModelListener {

    private JLabel startDateLabel;
    private JLabel endDateLabel;
    private JLabel interestLabel;
    private JLabel feesLabel;
    private JLabel minimumPaymentLabel;
    private JLabel endingBalanceLabel;

    public StatementDetailPanel() {
        setLayout(new GridLayout(6, 1));

        startDateLabel = new JLabel("Start Date: ");
        endDateLabel = new JLabel("End Date: ");
        interestLabel = new JLabel("Interest: ");
        feesLabel = new JLabel("Fees: ");
        minimumPaymentLabel = new JLabel("Minimum Payment: ");
        endingBalanceLabel = new JLabel("Ending Balance: ");

        add(startDateLabel);
        add(endDateLabel);
        add(interestLabel);
        add(feesLabel);
        add(minimumPaymentLabel);
        add(endingBalanceLabel);
    }

    @Override
    public void modelChanged(ModelEvent evt) {
        if (evt.getType() == ModelEventType.STATEMENT_SELECTED ||
            evt.getType() == ModelEventType.SIMULATION_COMPLETED) {

            Object payload = evt.getPayload();

            if (payload instanceof MonthlyStatement) {
                MonthlyStatement stmt = (MonthlyStatement) payload;

                startDateLabel.setText("Start Date: " + stmt.getStartDate());
                endDateLabel.setText("End Date: " + stmt.getEndDate());
                interestLabel.setText("Interest: " + stmt.getInterest());
                feesLabel.setText("Fees: " + stmt.getFees());

                // Minimum payment placeholder (computed by PaymentStrategy normally)
                minimumPaymentLabel.setText("Minimum Payment: (computed later)");

                endingBalanceLabel.setText("Ending Balance: " + stmt.getEndingBalance());
            }
        }
    }
}