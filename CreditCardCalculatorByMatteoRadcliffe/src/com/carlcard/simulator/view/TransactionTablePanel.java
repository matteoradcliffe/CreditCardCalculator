package com.carlcard.simulator.view;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;

import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.StatementLineItem;
import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;

/**
 * View panel that renders transactions in a tabular form.
 * 
 * TransactionTablePanel displays the list of transactions or line items
 * for a selected statement and updates when the model changes.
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

    @Override
    public void modelChanged(ModelEvent evt) {
        if (evt.getType() == ModelEventType.STATEMENT_SELECTED) {
            Object payload = evt.getPayload();
            if (payload instanceof MonthlyStatement) {
                MonthlyStatement stmt = (MonthlyStatement) payload;

                tableModel.setRowCount(0); // clear existing rows

                for (StatementLineItem item : stmt.getItems()) {
                    tableModel.addRow(new Object[] {
                            item.getDate(),
                            item.getDescription(),
                            item.getAmount(),
                            item.getType()
                    });
                }
            }
        }
    }
}