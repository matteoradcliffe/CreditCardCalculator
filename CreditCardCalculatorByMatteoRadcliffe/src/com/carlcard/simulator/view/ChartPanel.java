package com.carlcard.simulator.view;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

import com.carlcard.simulator.model.event.ModelEvent;
import com.carlcard.simulator.model.event.ModelEventType;
import com.carlcard.simulator.model.event.ModelListener;

/**
 * View panel that visualizes simulation data using charts.
 * 
 * ChartPanel renders trends such as balance over time, interest paid,
 * or rewards earned, based on the AccountSimulationResult.
 */

public final class ChartPanel extends JPanel implements ModelListener {

    private String message = "No data loaded";

    public ChartPanel() {
        setBackground(Color.WHITE);
    }

    @Override
    public void modelChanged(ModelEvent evt) {
        if (evt.getType() == ModelEventType.SIMULATION_COMPLETED) {
            message = "Balance history loaded";
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.drawString(message, 20, 20);
    }
}