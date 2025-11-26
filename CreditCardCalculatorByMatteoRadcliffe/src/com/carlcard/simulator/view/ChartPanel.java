package com.carlcard.simulator.view;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

import com.carlcard.simulator.controller.MainController;
import com.carlcard.simulator.model.AccountModel;
import com.carlcard.simulator.model.AccountSimulationResult;
import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;

/**
 * View panel that visualizes simulation data.
 *
 * This panel shows a simple text-based summary of the simulation.
 * More advanced charts could be added later.
 */
public final class ChartPanel extends JPanel implements ModelListener {

    private String message = "No data loaded";

    public ChartPanel() {
        setBackground(Color.WHITE);
    }

    public void refresh() {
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawString(message, 20, 20);
    }
}