package com.carlcard.simulator.view;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;

import com.carlcard.simulator.controller.MainController;
import com.carlcard.simulator.model.AccountModel;
import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.StatementLineItem;
import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;

/**
 * View panel that renders transactions in a tabular form.
 */
public final class TransactionTablePanel extends JPanel implements ModelListener {

    private JTable table;
    private DefaultTableModel tableModel;

    public TransactionTablePanel() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new Object[] { "Date", "Description", "Amount", "Type" }, 0);
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);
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