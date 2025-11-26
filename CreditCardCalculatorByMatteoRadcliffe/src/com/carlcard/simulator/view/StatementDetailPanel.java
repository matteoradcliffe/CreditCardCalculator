package com.carlcard.simulator.view;

import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;

import com.carlcard.simulator.controller.MainController;
import com.carlcard.simulator.model.AccountModel;
import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;

/**
 * View panel showing detailed information for a single monthly statement.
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

    public void refresh() {
    		revalidate();
        repaint();
    }

    @Override
    public void modelChanged(ModelEvent evt) {
        ModelEventType type = evt.getType();

        switch (type) {
            case STATEMENT_SELECTED:
            case SIMULATION_COMPLETED:
            case FILE_LOADED:
                refresh();
                break;

            default:
                break;
        }
    }
}