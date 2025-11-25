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

    private final MainController controller;
    private final AccountModel model;

    private JLabel startDateLabel;
    private JLabel endDateLabel;
    private JLabel interestLabel;
    private JLabel feesLabel;
    private JLabel minimumPaymentLabel;
    private JLabel endingBalanceLabel;

    public StatementDetailPanel(MainController controller) {
        this.controller = controller;
        this.model = controller.getModel();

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

        // Register listener
        model.addListener(this);
    }

    /**
     * Refreshes the panel based on the current statement in the model.
     */
    public void refresh() {
        MonthlyStatement stmt = getCurrentStatement();

        if (stmt != null) {
            startDateLabel.setText("Start Date: " + stmt.getStartDate());
            endDateLabel.setText("End Date: " + stmt.getEndDate());
            interestLabel.setText("Interest: " + stmt.getInterest());
            feesLabel.setText("Fees: " + stmt.getFees());
            minimumPaymentLabel.setText("Minimum Payment: (computed later)");
            endingBalanceLabel.setText("Ending Balance: " + stmt.getEndingBalance());
        }

        revalidate();
        repaint();
    }

    private MonthlyStatement getCurrentStatement() {
        if (model.getLastResult() == null)
            return null;

        // For now, always show the most recent statement
        return model
                .getLastResult()
                .getStatements()
                .get(model.getLastResult().getStatements().size() - 1);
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