package com.carlcard.simulator.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JFileChooser;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import com.carlcard.simulator.controller.MainController;
import com.carlcard.simulator.model.AccountSimulationConfig;
import com.carlcard.simulator.strategies.interest.InterestMethodType;
import com.carlcard.simulator.strategies.payment.PaymentBehaviorType;

import java.math.BigDecimal;

/**
 * Swing component representing the application menu bar.
 * 
 * MenuBarView exposes actions for opening files, configuring simulations,
 * and navigating statements, delegating events to controllers.
 */

public final class MenuBarView extends JMenuBar {

    private final MainController controller;

    public MenuBarView(MainController controller) {
        this.controller = controller;
        
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem compareStrategiesItem = new JMenuItem("Compare Payment Strategies");
        toolsMenu.add(compareStrategiesItem);
        
        JMenuItem compareAPRItem = new JMenuItem("Compare APRs");
        toolsMenu.add(compareAPRItem);

        compareAPRItem.addActionListener(e -> controller.showAPRComparison());


        JMenu fileMenu = new JMenu("File");
        JMenuItem openCsvItem = new JMenuItem("Open CSV...");
        fileMenu.add(openCsvItem);

        JMenu simMenu = new JMenu("Simulation");
        JMenuItem runSimItem = new JMenuItem("Run Simulation");
        simMenu.add(runSimItem);

        add(fileMenu);
        add(toolsMenu);
        add(simMenu);

        openCsvItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.getFileController().loadCsv();
            }
        });

        runSimItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Placeholder default config (UI would normally gather these)
                AccountSimulationConfig config = new AccountSimulationConfig(
                        PaymentBehaviorType.EARLY_TRANSACTOR,
                        InterestMethodType.AVERAGE_DAILY_BALANCE,
                        BigDecimal.ZERO,
                        new BigDecimal("0.35"),
                        new BigDecimal("0.40"),
                        "" // CSV path already loaded
                );

                controller.getSimulationController().runSimulation(config);
            }
        });
        
        compareStrategiesItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.showStrategyComparison();
            }
        });
    }
}