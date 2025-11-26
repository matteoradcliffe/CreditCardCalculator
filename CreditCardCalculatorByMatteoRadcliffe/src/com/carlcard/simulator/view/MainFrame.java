package com.carlcard.simulator.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import com.carlcard.simulator.controller.MainController;
import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;

/**
 * Top-level Swing frame for the CarlCard simulator.
 * 
 * MainFrame hosts the menu bar and main content panels, and coordinates
 * layout and high-level window behavior.
 */

public final class MainFrame extends JFrame implements ModelListener {

    private final MainController controller;

    private final MenuBarView menuBarView;
    private final AccountSummaryPanel summaryPanel;
    private final TransactionTablePanel transactionTablePanel;
    private final StatementDetailPanel statementDetailPanel;
    private final ChartPanel chartPanel;

    public MainFrame(MainController controller) {
        this.controller = controller;

        setTitle("Carl Card Simulator");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---- Create components ----
        this.menuBarView = new MenuBarView(controller);
        this.summaryPanel = new AccountSummaryPanel();
        this.transactionTablePanel = new TransactionTablePanel();
        this.statementDetailPanel = new StatementDetailPanel();
        this.chartPanel = new ChartPanel();

        setJMenuBar(menuBarView);

        // ---- Layout center area ----
        JPanel centerPanel = new JPanel(new BorderLayout());

        summaryPanel.setPreferredSize(new Dimension(250, 600));
        centerPanel.add(summaryPanel, BorderLayout.WEST);

        centerPanel.add(transactionTablePanel, BorderLayout.CENTER);

        statementDetailPanel.setPreferredSize(new Dimension(300, 600));
        centerPanel.add(statementDetailPanel, BorderLayout.EAST);

        add(centerPanel, BorderLayout.CENTER);

        // ---- Bottom chart ----
        chartPanel.setPreferredSize(new Dimension(1200, 200));
        add(chartPanel, BorderLayout.SOUTH);

        // ---- Register ALL views with the model ----
        controller.getModel().addListener(summaryPanel);
        controller.getModel().addListener(transactionTablePanel);
        controller.getModel().addListener(statementDetailPanel);
        controller.getModel().addListener(chartPanel);

        // Register this frame too (optional)
        controller.getModel().addListener(this);
    }

    @Override
    public void modelChanged(ModelEvent event) {
        ModelEventType type = event.getType();

        switch (type) {
            case FILE_LOADED:
            case SIMULATION_COMPLETED:
            case STATEMENT_SELECTED:
                summaryPanel.refresh();
                transactionTablePanel.refresh();
                statementDetailPanel.refresh();
                chartPanel.refresh();
                break;

            case ERROR_OCCURRED:
                // Could show dialog, for now do nothing
                break;
        }
    }
}